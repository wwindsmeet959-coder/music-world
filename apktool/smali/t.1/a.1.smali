.class public final Lt/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt/l0;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:LJ/j0;

.field public final d:LJ/j0;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lt/a;->a:I

    iput-object p2, p0, Lt/a;->b:Ljava/lang/String;

    sget-object p1, LX0/c;->e:LX0/c;

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lt/a;->c:LJ/j0;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lt/a;->d:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(Ls0/J;)I
    .locals 0

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object p1

    iget p1, p1, LX0/c;->b:I

    return p1
.end method

.method public final b(Ls0/J;)I
    .locals 0

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object p1

    iget p1, p1, LX0/c;->d:I

    return p1
.end method

.method public final c(Ls0/J;LP0/k;)I
    .locals 0

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object p1

    iget p1, p1, LX0/c;->c:I

    return p1
.end method

.method public final d(Ls0/J;LP0/k;)I
    .locals 0

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object p1

    iget p1, p1, LX0/c;->a:I

    return p1
.end method

.method public final e()LX0/c;
    .locals 1

    iget-object v0, p0, Lt/a;->c:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX0/c;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lt/a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lt/a;

    iget p1, p1, Lt/a;->a:I

    iget v1, p0, Lt/a;->a:I

    if-ne v1, p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public final f(Ld1/N;I)V
    .locals 2

    iget v0, p0, Lt/a;->a:I

    if-eqz p2, :cond_0

    and-int/2addr p2, v0

    if-eqz p2, :cond_1

    :cond_0
    iget-object p2, p1, Ld1/N;->a:Ld1/K;

    invoke-virtual {p2, v0}, Ld1/K;->f(I)LX0/c;

    move-result-object p2

    iget-object v1, p0, Lt/a;->c:LJ/j0;

    invoke-virtual {v1, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p1, Ld1/N;->a:Ld1/K;

    invoke-virtual {p1, v0}, Ld1/K;->o(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p2, p0, Lt/a;->d:LJ/j0;

    invoke-virtual {p2, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, Lt/a;->a:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lt/a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x28

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object v1

    iget v1, v1, LX0/c;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object v2

    iget v2, v2, LX0/c;->b:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object v2

    iget v2, v2, LX0/c;->c:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lt/a;->e()LX0/c;

    move-result-object v1

    iget v1, v1, LX0/c;->d:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
