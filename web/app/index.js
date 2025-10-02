const API_URL="http://localhost:8080/fcgi-bin/app.jar/";

const dotEl = document.getElementById('dot');
const resEl = document.getElementById('res');
const errorEls = document.getElementsByClassName('error');
const inputEls = document.getElementsByClassName('field');
const tableEl = document.getElementById('table');

const ranges = [[-5, 5], [-5, 5], [1, 4]]


const handleSubmit = (e) => {
  e.preventDefault();

  resetStyles();

  const rowValues = getData();
  if(!isDataValid(rowValues)) return;
  const values = rowValues.map(value => String(value));
  console.log(values)
  requestCalculations(values);
}
document.getElementById('form').addEventListener('submit', handleSubmit);

const getData = () => {
  return Array.from(inputEls).map(el => el.value);
}

const isDataValid = (values) => {
  const errors = [];
  const errorText = "Число должно быть от MIN до MAX";
  values.map((value, i) => {
    if(!isValueValid(value, ranges[i][0], ranges[i][1])) {
      errors.push(
        errorText
          .replace('MIN', `${ranges[i][0]}`)
          .replace('MAX', `${ranges[i][1]}`)
      );
    } else errors.push('');
  });
  setErrors(errors);
  return errors.filter(el => el !== "").length === 0;
}

const isValueValid = (n, min, max) => {
  const numberRegex = /^-?\d+(\.\d+)?$/;

  if (!numberRegex.test(n)) {
    return false;
  }

  const num = Number(n);
  return num >= min && num <= max;
}

const requestCalculations = (values) => {
  const req = {
    type: "calculate",
    x: values[0],
    y: values[1],
    r: values[2],
  }
  request(req);
}

const request = (req) => {
  toggleLoading();
  fetch(API_URL, {
    method: 'post',
    body: JSON.stringify(req),
  }).then(res => res.text())
    .then(res => processResponse(JSON.parse(res)));
}

const processResponse = (res) => {
  resetStyles();

  if(res.status === "get_table" || res.status === "reset_table") {
    renderTable(res.history);
  }
  else if(res.status === "error") {
    resEl.setAttribute('data-status', "error");
    resEl.innerText = res.error;
    renderTable(res.history);
  }
  else {
    resEl.setAttribute('data-status', res.history[0].hit_status ? "ok" : "error");
    resEl.innerText = res.history[0].res;
    placeDot([parseFloat(res.history[0].x), parseFloat(res.history[0].y), parseFloat(res.history[0].r)]);
    renderTable(res.history);
  }
}

const placeDot = (values) => {
  console.log(values);
  const size = 300;   // размер картинки
  const center = size / 2;
  const rpx = (size - 85) / 2;  // R в пикселях
  const scale = rpx / values[2];    // пикселей на 1 единицу по оси R

  const px = center + values[0] * scale;
  const py = center + values[1] * scale;

  dotEl.style.display = 'block';
  dotEl.style.left = `${px}px`;
  dotEl.style.bottom = `${py}px`;
}

const resetStyles = () => {
  resEl.removeAttribute('data-status');
  resEl.innerText = '';
  dotEl.style.display = 'none';
  Array.from(errorEls).forEach(errorEl => errorEl.removeAttribute('data-error'));
}

const setErrors = (errors) => {
  errors.map((error, i) => {
    errorEls[i].setAttribute('data-error', error);
  })
}

const toggleLoading = () => {
  resEl.setAttribute('data-status', 'loading');
}

const renderTable = (history) => {
  const tbody = document.getElementById('tbody');
  tbody.innerHTML = '';

  tableEl.setAttribute('data-visible', 'true');
  history.forEach((row, index) => {
    const tr = document.createElement('tr');
    tr.innerHTML = `
        <td data-label="Запрос №">${history.length - index}</td>
        <td data-label="RunTime (нано сек)">${row.run_time}</td>
        <td data-label="Координата X">${row.x}</td>
        <td data-label="Координата Y">${row.y}</td>
        <td data-label="Значение R">${row.r}</td>
        <td data-label="Результат">${row.res}</td>
      `;
    tbody.appendChild(tr);
  });
}

const resetTable = () => {
  tableRequests("reset_table");
}
document.getElementById('clear').addEventListener('click', resetTable);

const tableRequests = (type) => {
  const req = {
    type,
  }
  request(req);
}
window.addEventListener("load", () => tableRequests("get_table"));

const generateDot = () => {
  setInterval(() => {
    const x_btn = Math.random() * window.innerHeight;
    const y_btn = Math.random() * window.innerHeight;
    document.getElementById('generate_btn').style.top = x_btn;
    document.getElementById('generate_btn').style.left = y_btn;

    const x = (Math.random() * 10 - 5) % 5;
    const y = (Math.random() * 10 - 5) % 5;
    const r = (Math.random() * 8 - 4) % 5;
    inputEls[0].value = x;
    inputEls[1].value = y;
    inputEls[2].value = r;
    placeDot([x, y, r]);
  }, 2000)
}
document.getElementById('generate_btn').addEventListener('click', generateDot);