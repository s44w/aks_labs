<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/">
        <html lang="ru">
        <head><meta charset="UTF-8"/><title>Offline retail API</title></head>
        <body>
            <h1>Offline retail API</h1>
            <p>
                <a href="/api/stores">Магазины</a> |
                <a href="/api/items">Товары</a> |
                <a href="/api/inventory">Остатки</a>
            </p>
            <xsl:apply-templates select="stores | store | items | item | inventory | entry"/>
        </body>
        </html>
    </xsl:template>

    <xsl:template match="stores">
        <h2>Магазины</h2>
        <ul>
            <xsl:for-each select="store">
                <li><a href="/api/stores/{id}"><xsl:value-of select="name"/></a></li>
            </xsl:for-each>
        </ul>
    </xsl:template>

    <xsl:template match="store">
        <h2><xsl:value-of select="name"/></h2>
        <p>ID: <xsl:value-of select="id"/></p>
        <p>Адрес: <xsl:value-of select="address"/></p>
        <p>Телефон: <xsl:value-of select="phone"/></p>
        <p><a href="/api/inventory">Товары в магазинах</a></p>
    </xsl:template>

    <xsl:template match="items">
        <h2>Товары</h2>
        <ul>
            <xsl:for-each select="item">
                <li><a href="/api/items/{id}"><xsl:value-of select="name"/></a></li>
            </xsl:for-each>
        </ul>
    </xsl:template>

    <xsl:template match="item">
        <h2><xsl:value-of select="name"/></h2>
        <p>ID: <xsl:value-of select="id"/></p>
        <p>Артикул: <xsl:value-of select="sku"/></p>
        <p>Категория: <xsl:value-of select="category"/></p>
        <p><a href="/api/inventory">Остатки</a></p>
    </xsl:template>

    <xsl:template match="inventory">
        <h2>Остатки</h2>
        <ul>
            <xsl:for-each select="entry">
                <li>
                    <a href="/api/inventory/{id}">Запись <xsl:value-of select="id"/></a>:
                    <a href="/api/stores/{storeId}"><xsl:value-of select="storeName"/></a> —
                    <a href="/api/items/{itemId}"><xsl:value-of select="itemName"/></a>,
                    <xsl:value-of select="quantity"/> шт.,
                    <xsl:value-of select="unitPrice"/>
                </li>
            </xsl:for-each>
        </ul>
    </xsl:template>

    <xsl:template match="entry">
        <h2>Запись об остатке <xsl:value-of select="id"/></h2>
        <p>Магазин: <a href="/api/stores/{storeId}"><xsl:value-of select="storeName"/></a></p>
        <p>Товар: <a href="/api/items/{itemId}"><xsl:value-of select="itemName"/></a></p>
        <p>Количество: <xsl:value-of select="quantity"/></p>
        <p>Цена: <xsl:value-of select="unitPrice"/></p>
    </xsl:template>
</xsl:stylesheet>
