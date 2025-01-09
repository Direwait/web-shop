<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.CartItem" %>
<html>
<head>
    <title>Список cart item</title>
    <script>
            function deleteRow(cartItemId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteCartItem?id=" + cartItemId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(cartItemId, cartId, productId, cartItemQuantity) {
                    document.getElementById('editCartItemId').value = cartItemId;
                    document.getElementById('editCartId').value = cartId;
                    document.getElementById('editProductId').value = productId;
                    document.getElementById('editCartItemQuantity').value = cartItemQuantity;

                    document.getElementById('editForm').style.display = 'block';
                }

                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var cartItemId = document.getElementById('editCartItemId').value;
                    var cartId = document.getElementById('editCartId').value;
                    var productId = document.getElementById('editProductId').value;
                    var cartItemQuantity = document.getElementById('editCartItemQuantity').value;

                    var xhr = new XMLHttpRequest();

                    var params = "id=" + encodeURIComponent(cartItemId) +
                                 "&cartId=" + encodeURIComponent(cartId)+
                                 "&productId=" + encodeURIComponent(productId) +
                                 "&cartItemQuantity=" + encodeURIComponent(cartItemQuantity);
                    xhr.open("POST", "UpdateCartItem", true);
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

               function addCartItem() {
                   var cartId = document.getElementById('addCartId').value;
                   var productId = document.getElementById('addProductId').value;
                   var cartItemQuantity = document.getElementById('addCartItemQuantity').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "cartId=" + encodeURIComponent(cartId)+
                           "&productId="+encodeURIComponent(productId)+
                           "&cartItemQuantity="+encodeURIComponent(cartItemQuantity);

                       xhr.open("POST", "AddCartItem", true);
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
<h2>Список cart item</h2>
<a href="#" onclick="openAddModal()">Добавить новый cart item</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>ID корзины</th>
        <th>ID продукта</th>
        <th>Количество</th>
        <th>Действия</th>
    </tr>
    <%
        List<CartItem> listUser = (List<CartItem>) request.getAttribute("listUser");
        for (CartItem user : listUser) {
    %>
      <tr>
            <td><%= user.getCartItemId() %></td>
            <td><%= user.getCartId() %></td>
            <td><%= user.getProductId() %></td>
            <td><%= user.getCartItemQuantity() %></td>
            <td>
                <a href="#" onclick="openEditForm(<%= user.getCartItemId() %>, <%= user.getCartId() %>,<%= user.getProductId() %>, <%= user.getCartItemQuantity() %>)">Редактировать</a>
                <a href="#" onclick="deleteRow(<%= user.getCartItemId() %>)">Удалить</a>
            </td>
        </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать товар в корзине</h3>
    <input type="hidden" id="editCartItemId" />
    <input type="number" id="editCartId" />
    <input type="number" id="editProductId" />
    <input type="number" id="editCartItemQuantity" required />
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<!-- Модальное окно для добавления нового товара -->
<div id="addModal" style="display:none;">
    <h2>Добавить новый товар в корзину</h2>
    <form id="addForm" onsubmit="return addCartItem();">
        <label for="addClientId">ID клиента:</label>
        <input type="number" id="addCartId" name="cartId" required>

        <label for="addProductId">ID продукта:</label>
        <input type="number" id="addProductId" name="productId" required>

        <label for="addQuantity">Количество:</label>
        <input type="number" id="addCartItemQuantity" name="cartItemQuantity" required>

        <button type="submit">Добавить товар в корзину</button>
        <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>