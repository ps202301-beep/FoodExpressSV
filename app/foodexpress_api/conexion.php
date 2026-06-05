<?php
$host = "localhost";
$user = "root";
$password = "";
$database = "foodexpress_sv";

$conexion = mysqli_connect($host, $user, $password, $database);

if (!$conexion) {
    die(json_encode([
        "success" => false,
        "message" => "Error de conexión: " . mysqli_connect_error()
    ]));
}

mysqli_set_charset($conexion, "utf8");
?>