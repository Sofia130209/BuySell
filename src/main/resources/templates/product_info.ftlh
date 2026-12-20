<!DOCTYPE html>
<html>
<head>
    <title>BuySell</title>
</head>
<body>

    <h1>BuySell</h1>
    <hr>

    <h4>Подробная информация о товаре</h4>

    <#list images as img>
        <img src="/images/${img.id}" height="60px" /><br><br>
    </#list>
    <p><b>Название товара:</b> ${p.title}</p>
    <p><b>Описание товара:</b> ${p.description}</p>
    <p><b>Цена товара:</b> ${p.price}</p>
    <p><b>Город:</b> ${p.city}</p>
    <p><b>Автор:</b> ${p.author}</p>

    <h3>Удалить товар</h3>

    <form action="/product/delete/${p.id}" method="post">
        <input type="submit" value="Удалить товар" />
    </form>

</body>
</html>