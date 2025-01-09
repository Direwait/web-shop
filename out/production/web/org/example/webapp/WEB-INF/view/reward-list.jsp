<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Reward" %>
<html>
<head>
    <title>Список наград</title>
    <script>
            function deleteRow(rewardId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteReward?id=" + rewardId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(rewardId, rewardDescription, rewardPointsReq) {
                    document.getElementById('editRewardId').value = rewardId;
                    document.getElementById('editRewardDescription').value = rewardDescription;
                    document.getElementById('editRewardPointsReq').value = rewardPointsReq;

                    document.getElementById('editForm').style.display = 'block';
                }

                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                    var rewardId = document.getElementById('editRewardId').value;
                    var rewardDescription = document.getElementById('editRewardDescription').value;
                    var rewardPointsReq = document.getElementById('editRewardPointsReq').value;

                    var xhr = new XMLHttpRequest();
                    var params = "id=" + encodeURIComponent(rewardId) +
                                 "&rewardDescription=" + encodeURIComponent(rewardDescription)+
                                 "&rewardPointsReq=" + encodeURIComponent(rewardPointsReq);

                    xhr.open("POST", "UpdateReward", true);
                    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                    xhr.onreadystatechange = function () {
                        if (xhr.readyState === XMLHttpRequest.DONE) {
                            if (xhr.status === 200) {
                                alert("Награда обновлена успешно!");
                                closeEditForm();
                                location.reload(); // Перезагружаем страницу
                            } else {
                                alert("Ошибка при обновлении награды: " + xhr.responseText);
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

               function addReward() {
                   var rewardDescription = document.getElementById('addRewardDescription').value;
                   var rewardPointsReq = document.getElementById('addRewardPointsReq').value;

                       var xhr = new XMLHttpRequest();
                       var params =
                           "rewardDescription=" + encodeURIComponent(rewardDescription)+
                           "&rewardPointsReq=" + encodeURIComponent(rewardPointsReq);

                       xhr.open("POST", "AddReward", true);
                       xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                       xhr.onreadystatechange = function () {
                           if (xhr.readyState === XMLHttpRequest.DONE) {
                               if (xhr.status === 200) {
                                   alert("Награда добавлена успешно!");
                                   closeModal();
                                   location.reload();
                               } else {
                                   alert("Ошибка при добавлении награды: " + xhr.responseText);
                               }
                           }
                       };
                       xhr.send(params);
                       return false;
               }
        </script>
</head>
<body>
<h2>Список наград</h2>
<a href="#" onclick="openAddModal()">Добавить новую награду</a>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Описание</th>
        <th>Баллы для получения</th>
        <th>Действия</th>
    </tr>
    <%
        List<Reward> listUser = (List<Reward>) request.getAttribute("listUser");
        for (Reward user : listUser) {
    %>
      <tr>
            <td><%= user.getRewardId() %></td>
            <td><%= user.getRewardDescription() %></td>
            <td><%= user.getRewardPointsRequired() %></td>
            <td>
                <a href="#" onclick="openEditForm(<%= user.getRewardId() %>, '<%= user.getRewardDescription() %>', <%= user.getRewardPointsRequired() %>)">Редактировать</a>
                <a href="#" onclick="deleteRow(<%= user.getRewardId() %>)">Удалить</a>
            </td>
        </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h3>Редактировать награду</h3>
    <input type="hidden" id="editRewardId" />
    Описание: <input type="text" id="editRewardDescription" /><br/>
    Баллы: <input type="text" id="editRewardPointsReq" /><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить новую награду</h2>
     <form id="addForm" onsubmit="return addReward();">
            <input type="text" id="addRewardDescription" name="rewardDescription" required placeholder="Введите описание">
            <input type="number" id="addRewardPointsReq" name="rewardPointsReq" required placeholder="Введите требование по баллам">
            <button type="submit">Добавить корзину</button>
            <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>