<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Feedback" %>
<html>
<head>
    <title>Список коментариев</title>
    <script>
            function deleteRow(feedbackId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteFeedback?id=" + feedbackId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(feedbackId, clientId, feedbackComment, feedbackDate, feedbackRating) {
                document.getElementById('editFeedbackId').value = feedbackId;
                document.getElementById('editClientId').value = clientId;
                document.getElementById('editFeedbackComment').value = feedbackComment;
                document.getElementById('editFeedbackDate').value = feedbackDate;
                document.getElementById('editFeedbackRating').value = feedbackRating;

                // Показываем модальное окно редактирования
                document.getElementById('editForm').style.display = 'block';
            }


                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                        var feedbackId = document.getElementById('editFeedbackId').value;
                        var clientId = document.getElementById('editClientId').value;
                        var feedbackComment = document.getElementById('editFeedbackComment').value;
                        var feedbackDate = document.getElementById('editFeedbackDate').value;
                        var feedbackRating = document.getElementById('editFeedbackRating').value;

                    var xhr = new XMLHttpRequest();

                    var params = "id=" + encodeURIComponent(feedbackId) +
                                     "&clientId=" + encodeURIComponent(clientId) +
                                     "&feedbackComment=" + encodeURIComponent(feedbackComment) +
                                     "&feedbackDate=" + encodeURIComponent(feedbackDate) +
                                     "&feedbackRating=" + encodeURIComponent(feedbackRating);

                    xhr.open("POST", "UpdateFeedback", true);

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

               function addFeedback() {
                   var clientId = document.getElementById('addClientId').value;
                   var feedbackComment = document.getElementById('addFeedbackComment').value;
                   var feedbackDate = document.getElementById('addFeedbackDate').value;
                   var feedbackRating = document.getElementById('addFeedbackRating').value;

                   var xhr = new XMLHttpRequest();
                    var params =
                           "clientId=" + encodeURIComponent(categoryId) + "&" +
                           "feedbackComment=" + encodeURIComponent(feedbackComment) + "&" +
                           "feedbackDate=" + encodeURIComponent(feedbackDate) + "&" +
                           "feedbackRating=" + encodeURIComponent(feedbackRating);
                   xhr.open("POST", "AddFeedback", true);
                   xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                   xhr.onreadystatechange = function () {
                       if (xhr.readyState === XMLHttpRequest.DONE) {
                           if (xhr.status === 200) {
                               alert("Комментарий добавлен успешно!");
                               closeModal();
                               location.reload();
                           } else {
                               alert("Ошибка при добавлении комментария: " + xhr.responseText);
                           }
                       }
                   };
                   xhr.send(params);
                   return false;
               }
        </script>
</head>
<body>
<h2>Список отзывов</h2>
<a href="#" onclick="openAddModal()">Добавить нового клиента</a>
<table border="1">
    <tr>
        <th>ID отзыва</th>
        <th>Id клиента</th>
        <th>Комментарий</th>
        <th>Рейтинг</th>
        <th>Дата комментария</th>
        <th>Действие</th>
    </tr>
    <%
        List<Feedback> listUser = (List<Feedback>) request.getAttribute("listUser");
        for (Feedback user : listUser) {
    %>
      <tr>
          <td><%= user.getFeedbackId() %></td>
          <td><%= user.getClientId() %></td>
          <td><%= user.getFeedbackComment() %></td>
          <td><%= user.getFeedbackRating() %></td>
          <td><%= user.getFeedbackDate() %></td>
          <td>
              <a href="#" onclick="openEditForm(<%= user.getFeedbackId() %>,
               <%= user.getClientId() %>,
               '<%= user.getFeedbackComment() %>',
               '<%= user.getFeedbackRating() %>',
               '<%= user.getFeedbackDate() %>')">
               Редактировать</a>
              <a href="#" onclick="deleteRow(<%= user.getFeedbackId() %>)">Удалить</a>
          </td>
      </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h2>Редактировать отзыв</h2>
        ID отзыва: <input type="hidden" id="editFeedbackId" <br/>
        ID клиента: <input type="text" id="editClientId" required><br/>
        Комментарий: <textarea id="editFeedbackComment" required></textarea><br/>
        Дата: <input type="date" id="editFeedbackDate" required><br/>
        Рейтинг: <input type="number" id="editFeedbackRating" min="1" max="5" required><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить новый отзыв</h2>
    <form id="addForm" onsubmit="return addFeedback();">
        ID клиента: <input type="number" id="addClientId" name="clientId" required placeholder="Введите id клиента"><br/>
        Комментарий: <input type="text" id="addFeedbackComment" name="feedbackComment" required placeholder="Введите комментарий"><br/>
        Дата: <input type="date" id="addFeedbackDate" name="feedbackDate" required placeholder="Введите дату"><br/>
        Рейтинг: <input type="number" id="addFeedbackRating" name="feedbackRating" required placeholder="рейтинг" min="1" max="5" ><br/>
        <button type="submit">Добавить отзыв</button>
        <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>


</body>
</html>