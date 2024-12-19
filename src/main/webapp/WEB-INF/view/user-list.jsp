<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Client" %>
<html>
<head>
    <title>Список клиентов</title>
    <script>
            function deleteClient(clientId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "delete?id=" + clientId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(clientId, firstName, lastName, address, mail, password, points) {
                    document.getElementById('editClientId').value = clientId;
                    document.getElementById('editClientFirstName').value = firstName;
                    document.getElementById('editClientLastName').value = lastName;
                    document.getElementById('editClientAddress').value = address;
                    document.getElementById('editClientMail').value = mail;
                    document.getElementById('editClientPassword').value = password;
                    document.getElementById('editClientPoints').value = points;

                    document.getElementById('editForm').style.display = 'block';
                }

                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateClient()
                {
                    var clientId = document.getElementById('editClientId').value;
                    var firstName = document.getElementById('editClientFirstName').value;
                    var lastName = document.getElementById('editClientLastName').value;
                    var address = document.getElementById('editClientAddress').value;
                    var mail = document.getElementById('editClientMail').value;
                    var password = document.getElementById('editClientPassword').value;
                    var points = document.getElementById('editClientPoints').value;

                    var xhr = new XMLHttpRequest();

                   var params = "update?&id=" + encodeURIComponent(clientId) +
                                    "&firstName=" + encodeURIComponent(firstName) +
                                    "&lastName=" + encodeURIComponent(lastName) +
                                    "&mail=" + encodeURIComponent(password) +
                                    "&password=" + encodeURIComponent(address) +
                                    "&address=" + encodeURIComponent(mail) +
                                    "&points=" + encodeURIComponent(points);
                       xhr.open("POST", "update?" + params, true); // Добавляем параметры к URL

                       xhr.onreadystatechange = function () {
                           if (xhr.readyState === XMLHttpRequest.DONE) {
                               if (xhr.status === 200) {
                                   alert("Клиент обновлен успешно!");
                                   closeEditForm();
                                   location.reload(); // Перезагружаем страницу
                               } else {
                                   alert("Ошибка при обновлении клиента: " + xhr.responseText);
                               }
                           }
                       };
                   xhr.send();
                }

               function openAddClientModal() {
                   document.getElementById('addClientModal').style.display = 'block';
               }

               function closeModal() {
                   document.getElementById('addClientModal').style.display = 'none';
               }


               function addClient() {
                   var firstName = document.getElementById('addClientFirstName').value;
                       var lastName = document.getElementById('addClientLastName').value;
                       var address = document.getElementById('addClientAddress').value;
                       var mail = document.getElementById('addClientMail').value;
                       var password = document.getElementById('addClientPassword').value;
                       var points = document.getElementById('addClientPoints').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "firstName=" + encodeURIComponent(firstName) +
                           "&lastName=" + encodeURIComponent(lastName) +
                           "&address=" + encodeURIComponent(address) +
                           "&mail=" + encodeURIComponent(mail) +
                           "&password=" + encodeURIComponent(password) +
                           "&points=" + encodeURIComponent(points);

                       xhr.open("POST", "add", true);
                       xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                       xhr.onreadystatechange = function () {
                           if (xhr.readyState === XMLHttpRequest.DONE) {
                               if (xhr.status === 200) {
                                   alert("Клиент добавлен успешно!");
                                   closeModal(); // Закрываем модальное окно
                                   location.reload(); // Перезагружаем страницу
                               } else {
                                   alert("Ошибка при добавлении клиента: " + xhr.responseText);
                               }
                           }
                       };

                       xhr.send(params); // Отправляем параметры в теле запроса
                       return false; // Предотвращаем стандартное поведение формы
               }
        </script>
</head>
<body>
<h2>Список клиентов</h2>
<a href="#" onclick="openAddClientModal()">Добавить нового клиента</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Имя</th>
        <th>Фамилия</th>
        <th>Адрес</th>
        <th>Почта</th>
        <th>Пароль</th>
        <th>Очки лояльности</th>
        <th>Действия</th>
    </tr>
    <%
        List<Client> listUser = (List<Client>) request.getAttribute("listUser");
        for (Client user : listUser) {
    %>
    <tr>
        <td><%= user.getClientId() %></td>
        <td><%= user.getClientFirstName() %></td>
        <td><%= user.getClientLastName() %></td>
        <td><%= user.getClientAddress() %></td>
        <td><%= user.getClientMail() %></td>
        <td><%= user.getClientPassword() %></td>
        <td><%= user.getClientPoints() %></td>
        <td>
            <a href="#" onclick="openEditForm(<%= user.getClientId() %>,
             '<%= user.getClientFirstName() %>',
             '<%= user.getClientLastName() %>',
             '<%= user.getClientAddress() %>',
             '<%= user.getClientMail() %>',
             '<%= user.getClientPassword() %>',
             <%= user.getClientPoints() %>)">Редактировать</a>
            <a href="#" onclick="deleteClient(<%= user.getClientId() %>)">Удалить</a>
        </td>
    </tr>
    <%
        }
    %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать клиента</h3>
    <input type="hidden" id="editClientId" />
    Имя: <input type="text" id="editClientFirstName" /><br/>
    Фамилия: <input type="text" id="editClientLastName" /><br/>
    Адрес: <input type="text" id="editClientAddress" /><br/>
    Почта: <input type="text" id="editClientMail" /><br/>
    Пароль: <input type="text" id="editClientPassword" /><br/>
    Очки лояльности: <input type="number" id="editClientPoints" /><br/>
    <button onclick="updateClient()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addClientModal" style="display:none;">
    <h2>Добавить нового клиента</h2>
     <form id="addClientForm" onsubmit="return addClient();">
            <input type="text" id="addClientFirstName" name="firstName" placeholder="Имя" required>
            <input type="text" id="addClientLastName" name="lastName" placeholder="Фамилия" required>
            <input type="text" id="addClientAddress" name="address" placeholder="Адрес" required>
            <input type="email" id="addClientMail" name="mail" placeholder="Электронная почта" required>
            <input type="password" id="addClientPassword" name="password" placeholder="Пароль" required>
            <input type="number" id="addClientPoints" name="points" placeholder="Очки лояльности" required>
            <button type="submit">Добавить клиента</button>
            <button type="button" onclick="closeModal()">Отмена</button>
        </form>
</div>

</body>
</html>