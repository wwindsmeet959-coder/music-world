.class public final Lo/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X0;


# instance fields
.field public final d:Lo/n0;

.field public final e:LJ/j0;

.field public final f:LJ/j0;

.field public final g:LJ/j0;

.field public final h:LJ/j0;

.field public final i:LJ/f0;

.field public j:Z

.field public final k:LJ/j0;

.field public l:Lo/r;

.field public final m:LJ/h0;

.field public n:Z

.field public final o:Lo/S;

.field public final synthetic p:Lo/h0;


# direct methods
.method public constructor <init>(Lo/h0;Ljava/lang/Object;Lo/r;Lo/n0;)V
    .locals 10

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo/d0;->p:Lo/h0;

    iput-object p4, p0, Lo/d0;->d:Lo/n0;

    sget-object p1, LJ/W;->i:LJ/W;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lo/d0;->e:LJ/j0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x7

    invoke-static {v1, v1, v2, v3}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v3

    invoke-static {v3, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v3

    iput-object v3, p0, Lo/d0;->f:LJ/j0;

    new-instance v3, Lo/Z;

    invoke-virtual {p0}, Lo/d0;->d()Lo/z;

    move-result-object v5

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v4, v3

    move-object v6, p4

    move-object v7, p2

    move-object v9, p3

    invoke-direct/range {v4 .. v9}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    invoke-static {v3, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lo/d0;->g:LJ/j0;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lo/d0;->h:LJ/j0;

    const/high16 v0, -0x40800000    # -1.0f

    invoke-static {v0}, LJ/d;->L(F)LJ/f0;

    move-result-object v0

    iput-object v0, p0, Lo/d0;->i:LJ/f0;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/d0;->k:LJ/j0;

    iput-object p3, p0, Lo/d0;->l:Lo/r;

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p1

    invoke-virtual {p1}, Lo/Z;->c()J

    move-result-wide v3

    sget p1, LJ/b;->b:I

    new-instance p1, LJ/h0;

    invoke-direct {p1, v3, v4}, LJ/h0;-><init>(J)V

    iput-object p1, p0, Lo/d0;->m:LJ/h0;

    sget-object p1, Lo/t0;->a:Ljava/lang/Object;

    invoke-interface {p1, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object p3, p4, Lo/n0;->a:LD2/c;

    invoke-interface {p3, p2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lo/r;

    invoke-virtual {p2}, Lo/r;->b()I

    move-result p3

    const/4 p4, 0x0

    :goto_0
    if-ge p4, p3, :cond_0

    invoke-virtual {p2, p1, p4}, Lo/r;->e(FI)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lo/d0;->d:Lo/n0;

    iget-object p1, p1, Lo/n0;->b:LD2/c;

    invoke-interface {p1, p2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    :cond_1
    const/4 p1, 0x3

    invoke-static {v1, v1, v2, p1}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object p1

    iput-object p1, p0, Lo/d0;->o:Lo/S;

    return-void
.end method


# virtual methods
.method public final a()Lo/Z;
    .locals 1

    iget-object v0, p0, Lo/d0;->g:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo/Z;

    return-object v0
.end method

.method public final d()Lo/z;
    .locals 1

    iget-object v0, p0, Lo/d0;->f:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo/z;

    return-object v0
.end method

.method public final e()V
    .locals 4

    iget-object v0, p0, Lo/d0;->i:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    const/high16 v1, -0x40800000    # -1.0f

    cmpg-float v0, v0, v1

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lo/d0;->n:Z

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v0

    iget-object v0, v0, Lo/Z;->c:Ljava/lang/Object;

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v1

    iget-object v1, v1, Lo/Z;->d:Ljava/lang/Object;

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lo/d0;->k:LJ/j0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v0

    iget-object v0, v0, Lo/Z;->c:Ljava/lang/Object;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v0

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, Lo/Z;->b(J)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lo/Z;->f(J)Lo/r;

    move-result-object v0

    iput-object v0, p0, Lo/d0;->l:Lo/r;

    :cond_1
    :goto_0
    return-void
.end method

.method public final f(Ljava/lang/Object;Z)V
    .locals 12

    iget-object v0, p0, Lo/d0;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, p0, Lo/d0;->m:LJ/h0;

    iget-object v3, p0, Lo/d0;->g:LJ/j0;

    iget-object v6, p0, Lo/d0;->d:Lo/n0;

    if-eqz v1, :cond_0

    new-instance p2, Lo/Z;

    iget-object v0, p0, Lo/d0;->l:Lo/r;

    invoke-virtual {v0}, Lo/r;->c()Lo/r;

    move-result-object v9

    iget-object v5, p0, Lo/d0;->o:Lo/S;

    move-object v4, p2

    move-object v7, p1

    move-object v8, p1

    invoke-direct/range {v4 .. v9}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    invoke-virtual {v3, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lo/d0;->j:Z

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p1

    invoke-virtual {p1}, Lo/Z;->c()J

    move-result-wide p1

    invoke-virtual {v2, p1, p2}, LJ/h0;->i(J)V

    return-void

    :cond_0
    if-eqz p2, :cond_2

    iget-boolean p2, p0, Lo/d0;->n:Z

    if-nez p2, :cond_2

    invoke-virtual {p0}, Lo/d0;->d()Lo/z;

    move-result-object p2

    instance-of p2, p2, Lo/S;

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Lo/d0;->d()Lo/z;

    move-result-object p2

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lo/d0;->o:Lo/S;

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lo/d0;->d()Lo/z;

    move-result-object p2

    :goto_0
    iget-object v1, p0, Lo/d0;->p:Lo/h0;

    invoke-virtual {v1}, Lo/h0;->e()J

    move-result-wide v4

    const-wide/16 v10, 0x0

    cmp-long v4, v4, v10

    if-gtz v4, :cond_3

    move-object v5, p2

    goto :goto_1

    :cond_3
    invoke-virtual {v1}, Lo/h0;->e()J

    move-result-wide v4

    new-instance v7, Lo/T;

    invoke-direct {v7, p2, v4, v5}, Lo/T;-><init>(Lo/z;J)V

    move-object v5, v7

    :goto_1
    new-instance p2, Lo/Z;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    iget-object v9, p0, Lo/d0;->l:Lo/r;

    move-object v4, p2

    move-object v7, p1

    invoke-direct/range {v4 .. v9}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    invoke-virtual {v3, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p1

    invoke-virtual {p1}, Lo/Z;->c()J

    move-result-wide p1

    invoke-virtual {v2, p1, p2}, LJ/h0;->i(J)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lo/d0;->j:Z

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v0, v1, Lo/h0;->h:LJ/j0;

    invoke-virtual {v0, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lo/h0;->g()Z

    move-result p2

    if-eqz p2, :cond_5

    iget-object p2, v1, Lo/h0;->i:LT/t;

    invoke-virtual {p2}, LT/t;->size()I

    move-result v1

    :goto_2
    if-ge p1, v1, :cond_4

    invoke-virtual {p2, p1}, LT/t;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo/d0;

    iget-object v3, v2, Lo/d0;->m:LJ/h0;

    invoke-virtual {v3}, LJ/h0;->f()J

    move-result-wide v3

    invoke-static {v10, v11, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v10

    invoke-virtual {v2}, Lo/d0;->e()V

    add-int/lit8 p1, p1, 0x1

    goto :goto_2

    :cond_4
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_5
    return-void
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;Lo/z;)V
    .locals 1

    iget-object v0, p0, Lo/d0;->e:LJ/j0;

    invoke-virtual {v0, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lo/d0;->f:LJ/j0;

    invoke-virtual {v0, p3}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p3

    iget-object p3, p3, Lo/Z;->d:Ljava/lang/Object;

    invoke-static {p3, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p3

    iget-object p3, p3, Lo/Z;->c:Ljava/lang/Object;

    invoke-static {p3, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, Lo/d0;->f(Ljava/lang/Object;Z)V

    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo/d0;->k:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final h(Ljava/lang/Object;Lo/z;)V
    .locals 7

    iget-boolean v0, p0, Lo/d0;->j:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lo/d0;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, p0, Lo/d0;->i:LJ/f0;

    const/high16 v3, -0x40800000    # -1.0f

    if-eqz v1, :cond_1

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result v1

    cmpg-float v1, v1, v3

    if-nez v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lo/d0;->f:LJ/j0;

    invoke-virtual {v0, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p2

    const/high16 v0, -0x3fc00000    # -3.0f

    cmpg-float p2, p2, v0

    iget-object v1, p0, Lo/d0;->k:LJ/j0;

    if-nez p2, :cond_2

    move-object p2, p1

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p2

    :goto_0
    iget-object v4, p0, Lo/d0;->h:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    const/4 v6, 0x1

    xor-int/2addr v5, v6

    invoke-virtual {p0, p2, v5}, Lo/d0;->f(Ljava/lang/Object;Z)V

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p2

    cmpg-float p2, p2, v0

    const/4 v5, 0x0

    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    move v6, v5

    :goto_1
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v4, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p2

    const/4 v4, 0x0

    cmpl-float p2, p2, v4

    if-ltz p2, :cond_4

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object p1

    invoke-virtual {p1}, Lo/Z;->c()J

    move-result-wide p1

    invoke-virtual {p0}, Lo/d0;->a()Lo/Z;

    move-result-object v0

    long-to-float p1, p1

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p2

    mul-float/2addr p2, p1

    float-to-long p1, p2

    invoke-virtual {v0, p1, p2}, Lo/Z;->b(J)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p2

    cmpg-float p2, p2, v0

    if-nez p2, :cond_5

    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    iput-boolean v5, p0, Lo/d0;->j:Z

    invoke-virtual {v2, v3}, LJ/f0;->i(F)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "current value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lo/d0;->k:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", target: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lo/d0;->e:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", spec: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lo/d0;->d()Lo/z;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
