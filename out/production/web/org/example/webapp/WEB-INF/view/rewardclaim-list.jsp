<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.RewardClaim" %>
<html>
<head>
    <title>Список reward claim</title>
    <script>
            function deleteRow(rewardClaimId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteRewardClaim?id=" + rewardClaimId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(rewardClaimId, clientId, rewardId, rewardClaimDate) {
                document.getElementById('editRewardClaimId').value = rewardClaimId;
                document.getElementById('editClientId').value = clientId;
                document.getElementById('editRewardId').value = rewardId;
                document.getElementById('editRewardClaimDate').value = rewardClaimDate;

                document.getElementById('editForm').style.display = 'block';
            }


                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                var rewardClaimId = document.getElementById('editRewardClaimId').value;
                var clientId = document.getElementById('editClientId').value;
                var rewardId = document.getElementById('editRewardId').value;
                var rewardClaimDate = document.getElementById('editRewardClaimDate').value;

                    var xhr = new XMLHttpRequest();

                    var params = "id=" + encodeURIComponent(rewardClaimId) +
                                     "&clientId=" + encodeURIComponent(clientId) +
                                     "&rewardId=" + encodeURIComponent(rewardId) +
                                     "&rewardClaimDate=" + encodeURIComponent(rewardClaimDate);

                    xhr.open("POST", "UpdateRewardClaim", true);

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

               function addRewardClaim() {
                    var clientId = document.getElementById('addClientId').value;
                    var rewardId = document.getElementById('addRewardId').value;
                    var rewardClaimDate = document.getElementById('addRewardClaimDate').value;

                   var xhr = new XMLHttpRequest();
                    var params =
                           "clientId=" + encodeURIComponent(clientId) + "&" +
                           "rewardId=" + encodeURIComponent(rewardId) + "&" +
                           "rewardClaimDate=" + encodeURIComponent(rewardClaimDate);
                   xhr.open("POST", "AddRewardClaim", true);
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
<h2>Список reward claim</h2>
<a href="#" onclick="openAddModal()">Добавить нового reward claim</a>
<table border="1">
    <tr>
        <th>ID получения награды</th>
        <th>Id клиента</th>
        <th>ID награды</th>
        <th>Дата получения награды</th>
        <th>Действие</th>
    </tr>
    <%
        List<RewardClaim> listUser = (List<RewardClaim>) request.getAttribute("listUser");
        for (RewardClaim user : listUser) {
    %>
      <tr>
          <td><%= user.getRewardClaimId() %></td>
          <td><%= user.getClientId() %></td>
          <td><%= user.getRewardId() %></td>
          <td><%= user.getRewardClaimDate() %></td>
          <td>
              <a href="#" onclick="openEditForm(
              <%= user.getRewardClaimId() %>,
              <%= user.getClientId() %>,
              <%= user.getRewardId() %>,
              '<%= user.getRewardClaimDate() %>')"
              >Редактировать</a>
              <a href="#" onclick="deleteRow(<%= user.getRewardClaimId() %>)">Удалить</a>
          </td>
      </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h2>Редактировать reward claim</h2>
    ID reward claim: <input type="hidden" id="editRewardClaimId"><br/> <!-- Исправлено -->
    ID клиента: <input type="number" id="editClientId" required><br/>
    ID награды: <input type="number" id="editRewardId" required><br/>
    Дата получения награды: <input type="date" id="editRewardClaimDate" required><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить новый reward claim</h2>
    <form id="addForm" onsubmit="return addRewardClaim();">
            ID клиента: <input type="number" id="addClientId" required><br/>
            ID награды: <input type="number" id="addRewardId" required><br/>
            Дата получения награды: <input type="date" id="addRewardClaimDate" required><br/>
        <button type="submit">Добавить reward claim</button>
        <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>

</body>
</html>