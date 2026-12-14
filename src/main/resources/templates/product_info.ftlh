<!DOCTYPE html>

<html>

<head>
<title>BuySell</title>
</head>

<body>
<h1>BuySell</h1>
<hr>
<h4>Подробная информация о товаре</h4>
<b>Название товара: </b>${p.title}
<b>Описание товара: </b>${p.description}
<b>Цена товара: </b>${p.price}
<b>Город: </b>${p.city}
<b>Автор: </b>${p.author}
<h3>Удалить товар</h3>
<form action="/product/delete/${p.id}" method="post">
<input type="submit" value="Удалить товар" />
</form>
</body>

</html>