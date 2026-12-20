<!DOCTYPE html>
<html>
    <head>
        <title>BuySell</title>
    </head>
    <body>

        <h1>BuySell</h1>
        <hr>

        <h4>Товары со всей Беларуси</h4>

        <form action="/" method="get">
            <label>
                Поиск объявления по названию:
                <input type="text" name="title" />
            </label>
            <br>
            <input type="submit" value="Поиск" />
        </form>

        <#list products as p>
            <div>
                <p>
                    <b>${p.title}</b>
                    за <i>${p.price}</i>
                    | <a href="/product/${p.id}">Подробнее...</a>
                </p>
            </div>
        <#else>
            <h3>Товаров нет</h3>
        </#list>

        <hr>

        <h3>Создать новый товар</h3>

        <form action="/product/create" method="post" enctype="multipart/form-data">
            <label>
                Название объявления:
                <input type="text" name="title" />
            </label>
            <br><br>

            <label>
                Описание объявления:
                <input type="text" name="description" />
            </label>
            <br><br>

            <label>
                Цена объявления:
                <input type="number" name="price" />
            </label>
            <br><br>

            <label>
                Город:
                <input type="text" name="city" />
            </label>
            <br><br>

            <label>
                Автор объявления:
                <input type="text" name="author" />
            </label>
            <br><br>

            Первая фотография: <input type="file" name="file1" /><br><br>
            Вторая фотография: <input type="file" name="file2" /><br><br>
            Третья фотография: <input type="file" name="file3" /><br><br>

            <input type="submit" value="Добавить товар" />
        </form>

    </body>
</html>