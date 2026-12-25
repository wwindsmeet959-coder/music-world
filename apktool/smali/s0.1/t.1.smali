.class public final Ls0/t;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:LD2/f;


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 2

    iget-object v0, p0, Ls0/t;->q:LD2/f;

    new-instance v1, LP0/a;

    invoke-direct {v1, p3, p4}, LP0/a;-><init>(J)V

    invoke-interface {v0, p1, p2, v1}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls0/I;

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LayoutModifierImpl(measureBlock="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ls0/t;->q:LD2/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
