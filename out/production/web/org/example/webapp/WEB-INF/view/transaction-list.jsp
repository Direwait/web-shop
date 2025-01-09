<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Transaction" %>
<html>
<head>
    <title>Список транзакций</title>
    <script>
            function deleteRow(transactionId) {
                if (confirm('Вы уверены, что хотите удалить?')) {
                    var xhr = new XMLHttpRequest();
                    xhr.open("GET", "DeleteTransaction?id=" + transactionId, true);
                    xhr.onreadystatechange = function () {
                        if (xhr.readyState == 4 && xhr.status == 200) {
                            location.reload();
                        }
                    };
                    xhr.send();
                }
            }

            function openEditForm(transactionId, orderId, transactionDate, transactionAmount, transactionPoints) {
                document.getElementById('editTransactionId').value = transactionId;
                document.getElementById('editOrderId').value = orderId;
                document.getElementById('editTransactionDate').value = transactionDate;
                document.getElementById('editTransactionAmount').value = transactionAmount;
                document.getElementById('editTransactionPoints').value = transactionPoints;

                document.getElementById('editForm').style.display = 'block';
            }


                function closeEditForm() {
                    document.getElementById('editForm').style.display = 'none';
                }

                function updateRow() {
                var transactionId = document.getElementById('editTransactionId').value;
                var orderId = document.getElementById('editOrderId').value;
                var transactionDate = document.getElementById('editTransactionDate').value;
                var transactionAmount = document.getElementById('editTransactionAmount').value;
                var transactionPoints = document.getElementById('editTransactionPoints').value;

                    var xhr = new XMLHttpRequest();

                    var params = "id=" + encodeURIComponent(transactionId) +
                                     "&orderId=" + encodeURIComponent(orderId) +
                                     "&transactionDate=" + encodeURIComponent(transactionDate) +
                                     "&transactionAmount=" + encodeURIComponent(transactionAmount) +
                                     "&transactionPoints=" + encodeURIComponent(transactionPoints);

                    xhr.open("POST", "UpdateTransaction", true);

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

               function addTransaction() {
                    var orderId = document.getElementById('addOrderId').value;
                    var transactionDate = document.getElementById('addTransactionDate').value;
                    var transactionAmount = document.getElementById('addTransactionAmount').value;
                    var transactionPoints = document.getElementById('addTransactionPoints').value;

                   var xhr = new XMLHttpRequest();
                    var params =
                           "orderId=" + encodeURIComponent(orderId) + "&" +
                           "transactionDate=" + encodeURIComponent(transactionDate) + "&" +
                           "transactionAmount=" + encodeURIComponent(transactionAmount) + "&" +
                           "transactionPoints=" + encodeURIComponent(transactionPoints);
                   xhr.open("POST", "AddTransaction", true);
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
<h2>Список транзакций</h2>
<a href="#" onclick="openAddModal()">Добавить нового клиента</a>
<table border="1">
    <tr>
        <th>ID транзакции</th>
        <th>Id очереди</th>
        <th>Дата транзакции</th>
        <th>Сумма транзакции</th>
        <th>Баллы транзакции</th>
        <th>Действие</th>
    </tr>
    <%
        List<Transaction> listUser = (List<Transaction>) request.getAttribute("listUser");
        for (Transaction user : listUser) {
    %>
      <tr>
          <td><%= user.getTransactionId() %></td>
          <td><%= user.getOrderId() %></td>
          <td><%= user.getTransactionDate() %></td>
          <td><%= user.getTransactionAmount() %></td>
          <td><%= user.getTransactionPoints() %></td>
          <td>
              <a href="#" onclick="openEditForm(
              <%= user.getTransactionId() %>,
               <%= user.getOrderId() %>,
               '<%= user.getTransactionDate() %>',
               <%= user.getTransactionAmount() %>,
               <%= user.getTransactionPoints() %>)">
               Редактировать</a>
              <a href="#" onclick="deleteRow(<%= user.getTransactionId() %>)">Удалить</a>
          </td>
      </tr>
        <%
            }
        %>
</table>


<!-- Форма редактирования -->
<div id="editForm" style="display:none;">
    <h2>Редактировать отзыв</h2>
    ID транзакции: <input type="hidden" id="editTransactionId"><br/> <!-- Исправлено -->
    ID очереди: <input type="text" id="editOrderId" required><br/>
    Дата транзакции: <input type="date" id="editTransactionDate" required><br/>
    Сумма транзакции: <input type="number" id="editTransactionAmount" required><br/> <!-- Исправлено -->
    Начислить баллов: <input type="number" id="editTransactionPoints" required><br/>
    <button onclick="updateRow()">Сохранить изменения</button>
    <button onclick="closeEditForm()">Отмена</button>
</div>

<div id="addModal" style="display:none;">
    <h2>Добавить новую транзакцию</h2>
    <form id="addForm" onsubmit="return addTransaction();">
        ID очереди: <input type="number" id="addOrderId" name="OrderId" required placeholder="Введите id"><br/>
        Дата: <input type="date" id="addTransactionDate" name="TransactionDate" required placeholder="Введите дату"><br/>
        Сумма транзакции: <input type="number" id="addTransactionAmount" name="TransactionAmount" required><br/>
        Баллы: <input type="number" id="addTransactionPoints" name="TransactionPoints" required><br/>
        <button type="submit">Добавить отзыв</button>
        <button type="button" onclick="closeModal()">Отмена</button>
    </form>
</div>



</body>
</html>