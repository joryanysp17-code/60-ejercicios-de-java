DESARROLLO DE 16 EJERCICIOS DE PROGRAMACIÓN ORIENTADA A OBJETOS EN JAVA

Incluye los ejercicios marcados con un asterisco (*) en la guía:
02, 06, 09, 11, 14, 23, 27, 30, 36, 38, 42, 47, 51, 54, 57 y 60.

CONTENIDO
Cada ejercicio tiene su clase de dominio y una clase MainEjercicioNN para probarlo.
Todos los archivos están en el paquete por defecto para facilitar su apertura en NetBeans,
Eclipse, IntelliJ IDEA o Visual Studio Code.

REQUISITOS
JDK 17 o superior. El proyecto fue compilado y probado con JDK 21.

COMPILAR
Desde esta carpeta, ejecutar:
    javac -encoding UTF-8 *.java

EJECUTAR UN EJERCICIO
Ejemplo para el ejercicio 02:
    java MainEjercicio02

Los nombres de los Main son:
MainEjercicio02, MainEjercicio06, MainEjercicio09, MainEjercicio11,
MainEjercicio14, MainEjercicio23, MainEjercicio27, MainEjercicio30,
MainEjercicio36, MainEjercicio38, MainEjercicio42, MainEjercicio47,
MainEjercicio51, MainEjercicio54, MainEjercicio57 y MainEjercicio60.

CRITERIOS Y SUPUESTOS ACLARADOS
- Ejercicio 06: la guía no define pesos diferentes para las cuatro notas; por eso se usa promedio
  aritmético (todas tienen el mismo peso). Los rangos usados para el estado son: 4.5 o más =
  Promoción; 3.0 a menos de 4.5 = Aprobado; menos de 3.0 = Deficiente.
- Ejercicio 09: la tasa se ingresa como decimal; por ejemplo, 0.01 equivale al 1% mensual.
  La simulación aplica interés compuesto y no modifica el saldo real de la cuenta.
- Ejercicio 23: el enunciado deja los detalles de comportamiento abiertos; se implementa un dado
  configurable por número de caras y una operación que recibe dos objetos dado.
- Ejercicio 54: se valida una temperatura configurable de 20 a 75 grados Celsius como rango
  de operación adoptado para el ejercicio.
- Ejercicio 57: la contraseña generada contiene al menos una mayúscula, una minúscula, un número
  y un símbolo; longitud permitida de 8 a 64 caracteres. Se usa SecureRandom.
- Ejercicio 60: la calefacción utiliza histéresis de 1 °C para evitar encendidos y apagados continuos.

VALIDACIÓN
Los 34 archivos .java compilaron juntos con javac -encoding UTF-8 -Xlint:all sin errores ni
advertencias. También se ejecutó cada uno de los 16 programas MainEjercicioNN.
