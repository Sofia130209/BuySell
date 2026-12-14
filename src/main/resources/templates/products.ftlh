<!DOCTYPE html>

<html>

<head>
<title>BuySell</title>
</head>

<body>
<h1>BuySell</h1>
<hr>
<h4>Товары со всей Беларуси</h4>
<#list products as p>
    <div>
        <p><b>${p.title}</b> за <i>${p.price}</i> | <a href="/product/${p.id}">Подробнее...</a></p>
    </div>
</#list>
<hr>
<h3>Создать новый товар</h3>
<form action="/product/create" method="post">
Название объявления: <input type="text" name="title" /><br>
Опсиание объявления: <input type="text" name="description" /><br>
Цена объявления: <input type="number" name="price" /><br>
Город: <input type="text" name="city" /><br>
Автор объявления: <input type="text" name="author" /><br>

<input type="submit" value="Добавить товар" />
</form>
</body>

</html>