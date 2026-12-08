# Sistema polimórfico de notificaciones

Ejercicio guiado de Polimorfismo y Clases Abstractas (Software), Programación II, UDLA.

## Estructura

```
Notificacion (abstracta)
 ├── NotificacionEmail   (asunto)
 ├── NotificacionSMS     (numeroRemitente)
 └── NotificacionPush    (aplicacionOrigen)
GestorNotificaciones o---- ArrayList<Notificacion>
```

## Ejecutar

```bash
javac -d out src/*.java
java -cp out Main
```

## Pruebas mínimas
- Se envían un Email, un SMS y una Push.
- Las tres se guardan como referencias `Notificacion`.
- `enviarTodas()` llama a `n.enviar()` y cada objeto ejecuta su propia versión.
- No hay `instanceof` ni cadenas de if/else por tipo.
- Desafío: `contarNotificaciones()` y `previsualizarTodas()` (usa `mostrarInformacion()` sin enviar).

## Reflexión

**¿Por qué Notificacion no necesita saber cómo se envía un SMS?**
Porque solo define el contrato (`enviar()`). Cada subclase sabe cómo enviarse; la clase base se queda con lo común (destinatario y mensaje).

**¿Qué obliga a implementar el método abstracto?**
El compilador. Si una clase concreta hereda de una clase abstracta, tiene que implementar todos sus métodos abstractos o no compila.

**¿Por qué el ArrayList puede guardar objetos de tres clases distintas?**
Porque las tres son subtipos de `Notificacion` (relación "es un"). Una referencia del tipo padre puede apuntar a cualquier objeto hijo.

**¿Qué ocurriría si una subclase concreta no implementa enviar()?**
Error de compilación. La única salida sería declarar esa subclase también como `abstract`, y entonces no se podría instanciar.
