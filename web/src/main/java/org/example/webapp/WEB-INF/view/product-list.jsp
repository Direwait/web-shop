<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Product" %>
<html>
<head>
    <title>Список продуктов</title>
    <script>
            function deleteRow(productId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteProduct?id=" + productId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(productId,categoryId, productName, productPrice, productImg) {
                    document.getElementById('editProductId').value = productId;
                    document.getElementById('editCategoryId').value = categoryId;
                    document.getElementById('editProductName').value = productName;
                    document.getElementById('editProductPrice').value = productPrice;
                    document.getElementById('editProductImg').value = productImg;

                    document.getElementById('editForm').style.display = 'block';
                }


                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var productId = document.getElementById('editProductId').value;
                        var categoryId = document.getElementById('editCategoryId').value;
                        var productName = document.getElementById('editProductName').value;
                        var productPrice = document.getElementById('editProductPrice').value;
                        var productImg = document.getElementById('editProductImg').value;

                    var xhr = new XMLHttpRequest();

                    // Формируем параметры для отправки
                    var params = "id=" + encodeURIComponent(productId) +
                                     "&categoryId=" + encodeURIComponent(categoryId) +
                                     "&productName=" + encodeURIComponent(productName) +
                                     "&productPrice=" + encodeURIComponent(productPrice) +
                                     "&productImg=" + encodeURIComponent(productImg);

                    xhr.open("POST", "UpdateProduct", true);

                    // Устанавливаем заголовок Content-Type
                    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                    xhr.onreadystatechange = function () {
                        if (xhr.readyState === XMLHttpRequest.DONE) {
                            if (xhr.status === 200) {
                                alert("Клиент обновлен успешно!");
                                closeEditForm();
                                location.reload();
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

               function addProduct() {
                   var categoryId = document.getElementById('addCategoryId').value;
                   var productName = document.getElementById('addProductName').value;
                   var productPrice = document.getElementById('addProductPrice').value;
                   var productImg = document.getElementById('addProductImg').value;

                   var xhr = new XMLHttpRequest();
                    var params =
                           "categoryId=" + encodeURIComponent(categoryId) + "&" +
                           "productName=" + encodeURIComponent(productName) + "&" +
                           "productPrice=" + encodeURIComponent(productPrice) + "&" +
                           "productImg=" + encodeURIComponent(productImg);
                   xhr.open("POST", "AddProduct", true);
                   xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                   xhr.onreadystatechange = function () {
                       if (xhr.readyState === XMLHttpRequest.DONE) {
                           if (xhr.status === 200) {
                               alert("Клиент добавлен успешно!");
                               closeModal();
                               location.reload();
                           } else {
                               alert("Ошибка при добавлении продукта: " + xhr.responseText);
                           }
                       }
                   };

                   xhr.send(params);
                   return false;
               }
        </script>
</head>
<body>
<h2>Список продуктов</h2>
<a href="#" onclick="openAddModal()">Добавить нового клиента</a>
<table border="1">
    <tr>
        <th>ID продукта</th>
        <th>Id категории</th>
        <th>Название категории</th>
        <th>Цена товара</th>
        <th>Изображение</th>
        <th>Действие</th>

    </tr>
    <%
        List<Product> listUser = (List<Product>) request.getAttribute("listUser");
        for (Product user : listUser) {
    %>
      <tr>
          <td><%= user.getProductId() %></td>
          <td><%= user.getCategoryId() %></td>
          <td><%= user.getProductName() %></td>
          <td><%= user.getProductPrice() %></td>
          <td><%= user.getProductImg() %></td>
          <td>
              <a href="#" onclick="openEditForm(<%= user.getProductId() %>,
               <%= user.getCategoryId() %>,
               '<%= user.getProductName() %>',
               <%= user.getProductPrice() %>,
               '<%= user.getProductImg() %>')">
               Редактировать</a>
              <a href="#" onclick="deleteRow(<%= user.getProductId() %>)">Удалить</a>
          </td>
      </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать категорию</h3>
    <input type="hidden" id="editProductId" />
    Id категории: <input type="text" id="editCategoryId" placeholder="Введите id категории" required /><br/>
    Название продукта: <input type="text" id="editProductName" placeholder="Введите название продукта" required /><br/>
    Цена: <input type="number" id="editProductPrice" placeholder="Введите цену" required /><br/>
    Изображение: <input type="text" id="editProductImg" placeholder="Введите URL изображения" /><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<!-- Форма добавления нового продукта -->
<div id="addModal" style="display:none;">
    <h2>Добавить новый продукт</h2>
    <form id="addForm" onsubmit="return addProduct();">
        ID категории: <input type="text" id="addCategoryId" name="categoryId" required placeholder="Введите id категории"><br/>
        Название продукта: <input type="text" id="addProductName" name="productName" required placeholder="Введите название продукта"><br/>
        Цена: <input type="text" id="addProductPrice" name="productPrice" required placeholder="Введите цену"><br/>
        Изображение: <input type="text" id="addProductImg" name="productImg" placeholder="Введите URL изображения"><br/>
        <button type="submit">Добавить категорию</button>
        <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>


</body>
</html>