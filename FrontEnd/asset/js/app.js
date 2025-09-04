const setTitle = document.getElementById("setTitle");

const setContent = document.getElementById("setContent");

const setImg = document.getElementById("setImg");

const setName = document.getElementById("setName");

const showName = document.getElementById("showName");

const labelImg = document.getElementById("labelImg");

const labelTitle = document.getElementById("showTitle");

const labelContent = document.getElementById("showContent");

setName.addEventListener("input", () => {
  showName.innerText = setName.value;
});

setTitle.addEventListener("input", () => {
  labelTitle.innerText = setTitle.value;
});

setContent.addEventListener("input", () => {
  labelContent.innerText = setContent.value;
});

setImg.addEventListener('change', () => {
  const file = setImg.files[0];
  if (file) {
    const reader = new FileReader();
    reader.onload = e => {
      labelImg.src = e.target.result; 
    };
    reader.readAsDataURL(file);
}
});


// For Date

const today = new Date();

// Format as YYYY-MM-DD (you can change format if needed)
const yyyy = today.getFullYear();
const mm = String(today.getMonth() + 1).padStart(2, '0');
const dd = String(today.getDate()).padStart(2, '0');
const todayStr = `${yyyy}-${mm}-${dd}`;

// Show in label
document.getElementById('dateLabel').innerText = todayStr;

const options = { day: '2-digit', month: 'long', year: 'numeric' };
document.getElementById('dateLabel').innerText = today.toLocaleDateString('en-US', options);
