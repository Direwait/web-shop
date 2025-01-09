<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Category" %>
<html>
<head>
    <title>Список клиентов</title>
    <script>
            function deleteRow(categoryId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteCategory?id=" + categoryId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(categoryId, categoryName) {

                    document.getElementById('editCategoryId').value = categoryId;
                    document.getElementById('editCategoryName').value = categoryName;

                    document.getElementById('editForm').style.display = 'block';
                }


                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var categoryId = document.getElementById('editCategoryId').value;
                    var categoryName = document.getElementById('editCategoryName').value;

                    var xhr = new XMLHttpRequest();

                    // Формируем параметры для отправки
                    var params = "id=" + encodeURIComponent(categoryId) +
                                 "&categoryName=" + encodeURIComponent(categoryName);

                    xhr.open("POST", "UpdateCategory", true); // Указываем только URL без параметров

                    // Устанавливаем заголовок Content-Type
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

               function addCategory() {
                   var categoryName = document.getElementById('addCategoryName').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "categoryName=" + encodeURIComponent(categoryName);

                       xhr.open("POST", "AddCategory", true);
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
<h2>Список категорий</h2>
<a href="#" onclick="openAddModal()">Добавить новую категорию</a>
<table border="1">
    <tr>
        <th>ID категории</th>
        <th>Название категории</th>
        <th>Действия</th>
    </tr>
    <%
        List<Category> listUser = (List<Category>) request.getAttribute("listUser");
        for (Category user : listUser) {
    %>
      <tr>
            <td><%= user.getCategoryId() %></td>
            <td><%= user.getName() %></td>
            <td>
                <a href="#" onclick="openEditForm(<%= user.getCategoryId() %>, '<%= user.getName() %>')">Редактировать</a>
                <a href="#" onclick="deleteRow(<%= user.getCategoryId() %>)">Удалить</a>
            </td>
        </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать категорию</h3>
    <input type="hidden" id="editCategoryId" />
    Id клиента: <input type="text" id="editCategoryName" /><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить новую категорию</h2>
     <form id="addForm" onsubmit="return addCategory();">
            <input type="text" id="addCategoryName" name="categoryName" required>
            <button type="submit">Добавить корзину</button>
            <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>