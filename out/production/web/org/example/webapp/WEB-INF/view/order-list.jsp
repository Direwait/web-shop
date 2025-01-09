<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Order" %>
<html>
<head>
    <title>Список очередей</title>
    <script>
            function deleteRow(orderId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteOrder?id=" + orderId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(orderId,clientId) {
                    document.getElementById('editOrderId').value = orderId;
                    document.getElementById('editClientId').value = clientId;

                    document.getElementById('editForm').style.display = 'block';
                }

                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var orderId = document.getElementById('editOrderId').value;
                    var clientId = document.getElementById('editClientId').value;

                    var xhr = new XMLHttpRequest();
                    var params = "id=" + encodeURIComponent(orderId) +
                                 "&clientId=" + encodeURIComponent(clientId);

                    xhr.open("POST", "UpdateOrder", true);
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
                    xhr.send(params);
                }

               function openAddModal() {
                   document.getElementById('addModal').style.display = 'block';
               }
               function closeModal() {
                   document.getElementById('addModal').style.display = 'none';
               }

               function addOrder() {
                   var clientId = document.getElementById('addClientId').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "clientId=" + encodeURIComponent(clientId);

                       xhr.open("POST", "AddOrder", true);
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
        List<Order> listUser = (List<Order>) request.getAttribute("listUser");
        for (Order user : listUser) {
    %>
      <tr>
            <td><%= user.getOrderId() %></td>
            <td><%= user.getClientId() %></td>
            <td>
                <a href="#" onclick="openEditForm(<%= user.getOrderId() %>, <%= user.getClientId() %>)">Редактировать</a>
                <a href="#" onclick="deleteRow(<%= user.getOrderId() %>)">Удалить</a>
            </td>
        </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать клиента</h3>
    <input type="hidden" id="editOrderId" />
    Id клиента: <input type="number" id="editClientId" /><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить нового клиента</h2>
     <form id="addForm" onsubmit="return addOrder();">
            <input type="number" id="addClientId" name="clientId" required>
            <button type="submit">Добавить корзину</button>
            <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>