#!/bin/bash

echo "=========================================="
echo "Probando Spring Boot REST Service"
echo "=========================================="
echo ""

BASE_URL="http://localhost:8080/api/mensajes"

echo "1. Test endpoint de prueba"
echo "GET $BASE_URL/test"
curl -s $BASE_URL/test
echo -e "\n"

echo "=========================================="
echo "2. GET con Path Variable"
echo "GET $BASE_URL/HolaMundo"
curl -s $BASE_URL/HolaMundo | jq '.'
echo ""

echo "=========================================="
echo "3. GET con Query Parameters"
echo "GET $BASE_URL?texto=Hola&prefijo=Inicio&sufijo=Fin"
curl -s "$BASE_URL?texto=Hola&prefijo=Inicio&sufijo=Fin" | jq '.'
echo ""

echo "=========================================="
echo "4. POST - JSON Body Completo"
echo "POST $BASE_URL/procesar"
curl -s -X POST $BASE_URL/procesar \
  -H "Content-Type: application/json" \
  -d '{"mensaje":"Hola desde Spring Boot","prefijo":"[INFO]","sufijo":"[OK]"}' | jq '.'
echo ""

echo "=========================================="
echo "5. POST - Respuesta Simple"
echo "POST $BASE_URL/simple"
curl -s -X POST $BASE_URL/simple \
  -H "Content-Type: application/json" \
  -d '{"mensaje":"Mensaje simple"}'
echo -e "\n"

echo "=========================================="
echo "6. GET - Convertir a Mayúsculas"
echo "GET $BASE_URL/mayusculas?texto=hola mundo"
curl -s "$BASE_URL/mayusculas?texto=hola mundo"
echo -e "\n"

echo "=========================================="
echo "7. GET - Convertir a Minúsculas"
echo "GET $BASE_URL/minusculas?texto=HOLA MUNDO"
curl -s "$BASE_URL/minusculas?texto=HOLA MUNDO"
echo -e "\n"

echo "=========================================="
echo "8. GET - Invertir Mensaje"
echo "GET $BASE_URL/invertir/hola"
curl -s $BASE_URL/invertir/hola | jq '.'
echo ""

echo "=========================================="
echo "9. POST - Repetir Mensaje"
echo "POST $BASE_URL/repetir?veces=3"
curl -s -X POST "$BASE_URL/repetir?veces=3" \
  -H "Content-Type: application/json" \
  -d '{"mensaje":"Hola "}'
echo -e "\n"

echo "=========================================="
echo "10. Test de Validación (debe fallar)"
echo "POST $BASE_URL/procesar - Sin mensaje"
curl -s -X POST $BASE_URL/procesar \
  -H "Content-Type: application/json" \
  -d '{"mensaje":""}' | jq '.'
echo ""

echo "=========================================="
echo "Todas las pruebas completadas!"
echo "=========================================="
