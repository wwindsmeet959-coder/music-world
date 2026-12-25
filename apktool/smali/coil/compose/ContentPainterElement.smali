.class public final Lcoil/compose/ContentPainterElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:LG1/r;

.field public final b:LV/d;

.field public final c:Ls0/j;

.field public final d:F

.field public final e:Lc0/l;


# direct methods
.method public constructor <init>(LG1/r;LV/d;Ls0/j;FLc0/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    iput-object p2, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    iput-object p3, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    iput p4, p0, Lcoil/compose/ContentPainterElement;->d:F

    iput-object p5, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcoil/compose/ContentPainterElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcoil/compose/ContentPainterElement;

    iget-object v1, p1, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    iget-object v3, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    iget-object v3, p1, Lcoil/compose/ContentPainterElement;->b:LV/d;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    iget-object v3, p1, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcoil/compose/ContentPainterElement;->d:F

    iget v3, p1, Lcoil/compose/ContentPainterElement;->d:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    iget-object p1, p1, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final f()LV/p;
    .locals 2

    new-instance v0, LG1/y;

    invoke-direct {v0}, LV/p;-><init>()V

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    iput-object v1, v0, LG1/y;->q:LG1/r;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    iput-object v1, v0, LG1/y;->r:LV/d;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    iput-object v1, v0, LG1/y;->s:Ls0/j;

    iget v1, p0, Lcoil/compose/ContentPainterElement;->d:F

    iput v1, v0, LG1/y;->t:F

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    iput-object v1, v0, LG1/y;->u:Lc0/l;

    return-object v0
.end method

.method public final g(LV/p;)V
    .locals 5

    check-cast p1, LG1/y;

    iget-object v0, p1, LG1/y;->q:LG1/r;

    invoke-virtual {v0}, LG1/r;->h()J

    move-result-wide v0

    iget-object v2, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    invoke-virtual {v2}, LG1/r;->h()J

    move-result-wide v3

    invoke-static {v0, v1, v3, v4}, Lb0/f;->a(JJ)Z

    move-result v0

    iput-object v2, p1, LG1/y;->q:LG1/r;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    iput-object v1, p1, LG1/y;->r:LV/d;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    iput-object v1, p1, LG1/y;->s:Ls0/j;

    iget v1, p0, Lcoil/compose/ContentPainterElement;->d:F

    iput v1, p1, LG1/y;->t:F

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    iput-object v1, p1, LG1/y;->u:Lc0/l;

    if-nez v0, :cond_0

    invoke-static {p1}, Lu0/f;->o(Lu0/w;)V

    :cond_0
    invoke-static {p1}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lcoil/compose/ContentPainterElement;->d:F

    invoke-static {v2, v0, v1}, Lm0/a;->a(FII)I

    move-result v0

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ContentPainterElement(painter="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->a:LG1/r;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", alignment="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->b:LV/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", contentScale="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->c:Ls0/j;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", alpha="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcoil/compose/ContentPainterElement;->d:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", colorFilter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcoil/compose/ContentPainterElement;->e:Lc0/l;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
