# Flyweight

O Flyweight é um padrão de projeto estrutural que ajuda a economizar memória compartilhando partes comuns de vários objetos. Resumindo: em vez de criar muitos objetos iguais, você reaproveita os que têm dados iguais e só guarda separadamente o que é diferente.

No exemplo usado, foi pensado no controle de pessoas atendidas por uma UBS em determinada cidade, onde abrange mais de um bairro, reaproveitando assim as informações de bairros que se repetem.

![](flyweight.png)