Algoritmo ejercicio4
    Definir num, digitos Como Entero
    
    Escribir "Introduce un número"
    Leer num
    
    digitos <- 0
    
    Repetir
        num <- Trunc(num / 10)
        digitos <- digitos + 1
    Hasta Que num = 0
    
    Escribir "Cantidad de dígitos: ", digitos
FinAlgoritmo