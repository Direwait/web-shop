<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Cart" %>
<html>
<head>
    <title>Список клиентов</title>
    <script>
            function deleteRow(cartId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteCart?id=" + cartId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(cartId,clientId) {
                    document.getElementById('editCartId').value = cartId;
                    document.getElementById('editClientId').value = clientId;

                    document.getElementById('editForm').style.display = 'block';
                }

                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var cartId = document.getElementById('editCartId').value;
                    var clientId = document.getElementById('editClientId').value;

                    var xhr = new XMLHttpRequest();

                    // Формируем параметры для отправки
                    var params = "id=" + encodeURIComponent(cartId) +
                                 "&clientId=" + encodeURIComponent(clientId);

                    xhr.open("POST", "UpdateCart", true);
                    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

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

                    // Отправляем параметры в теле запроса
                    xhr.send(params);
                }



               function openAddModal() {
                   document.getElementById('addModal').style.display = 'block';
               }
               function closeModal() {
                   document.getElementById('addModal').style.display = 'none';
               }

               function addCart() {
                   var clientId = document.getElementById('addClientId').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "clientId=" + encodeURIComponent(clientId);

                       xhr.open("POST", "AddCart", true);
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

                       xhr.send(params);
                       return false;
               }
        </script>
</head>
<body>
<h2>Список корзин</h2>
<a href="#" onclick="openAddModal()">Добавить нового клиента</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>ID клиента</th>
        <th>Действия</th>
    </tr>
    <%
        List<Cart> listUser = (List<Cart>) request.getAttribute("listUser");
        for (Cart user : listUser) {
    %>
      <tr>
            <td><%= user.getCartId() %></td>
            <td><%= user.getClientId() %></td>
            <td>
                <a href="#" onclick="openEditForm(<%= user.getCartId() %>, <%= user.getClientId() %>)">Редактировать</a>
                <a href="#" onclick="deleteRow(<%= user.getCartId() %>)">Удалить</a>
            </td>
        </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать клиента</h3>
    <input type="hidden" id="editCartId" />
    Id клиента: <input type="number" id="editClientId" /><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить нового клиента</h2>
     <form id="addForm" onsubmit="return addCart();">
            <input type="number" id="addClientId" name="clientId" required>
            <button type="submit">Добавить корзину</button>
            <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>