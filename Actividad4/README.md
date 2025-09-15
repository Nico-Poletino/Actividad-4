# Trabajo Práctico 4 - Método equals() en Java

## Objetivo
Este proyecto demuestra cómo funciona el método `equals()` en Java para comparar objetos por contenido en lugar de por referencia.

## Conceptos Aprendidos

### 1. Comparación por Referencia vs Contenido
- **Referencia (`==`)**: Compara si dos variables apuntan al mismo objeto en memoria
- **Contenido (`equals()`)**: Compara el contenido/estado de los objetos

### 2. Sobrescritura del método equals()
La clase `Producto` sobrescribe `equals()` para que dos productos sean iguales si tienen el mismo código, sin importar nombre o precio.

### 3. Contrato de equals()
- **Reflexividad**: `x.equals(x)` debe ser `true`
- **Simetría**: Si `x.equals(y)` es `true`, entonces `y.equals(x)` debe ser `true`
- **Transitividad**: Si `x.equals(y)` y `y.equals(z)` son `true`, entonces `x.equals(z)` debe ser `true`
- **Consistencia**: Múltiples llamadas deben devolver el mismo resultado
- **No nulo**: `x.equals(null)` debe ser `false`

### 4. Relación con hashCode()
Cuando sobrescribimos `equals()`, también debemos sobrescribir `hashCode()` para mantener la consistencia en colecciones basadas en hash.

## Estructura del Proyecto

```
src/
├── Producto.java    # Clase con equals() y hashCode() sobrescritos
└── Main.java        # Demostración del uso de equals() y contains()
```

## Cómo Ejecutar

1. Compilar:
   ```bash
   javac src/*.java
   ```

2. Ejecutar:
   ```bash
   java -cp src Main
   ```

## Resultado Esperado

El programa demuestra:
- Comparación por referencia vs contenido
- Uso de `equals()` para comparar productos por código
- Uso de `contains()` en listas para evitar duplicados
- Importancia de sobrescribir `hashCode()` junto con `equals()`

## Conclusiones

✅ **Diferenciar comparación por referencia y por contenido**
✅ **Aplicar equals() en operaciones con colecciones**  
✅ **Respetar el contrato de igualdad**
