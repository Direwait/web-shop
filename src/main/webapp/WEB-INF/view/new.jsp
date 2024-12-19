<form id="addClientForm" onsubmit="return addClient();">
    <input type="text" id="firstName" name="firstName" placeholder="Имя" required>
    <input type="text" id="lastName" name="lastName" placeholder="Фамилия" required>
    <input type="text" id="address" name="address" placeholder="Адрес" required>
    <input type="email" id="mail" name="mail" placeholder="Электронная почта" required>
    <input type="password" id="password" name="password" placeholder="Пароль" required>
    <input type="number" id="points" name="points" placeholder="Баллы" required>
    <button type="submit">Добавить клиента</button>
</form>

<script>
function addClient() {
    var form = document.getElementById('addClientForm');
    var formData = new FormData(form);
        var xhr = new XMLHttpRequest();
        xhr.open("POST", "add", true);

        xhr.onreadystatechange = function () {
            if (xhr.readyState === XMLHttpRequest.DONE) {
                if (xhr.status === 200) {
                    alert("Клиент добавлен успешно!");
                    location.reload(); // Перезагружаем страницу
                } else {
                    alert("Ошибка при добавлении клиента: " + xhr.responseText);
                }
            }
        };

        xhr.send(formData);
        return false; // Предотвращаем стандартное поведение формы
    }
    </script>
