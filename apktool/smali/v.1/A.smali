.class public final Lv/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lv/B;

.field public final c:LJ/g0;

.field public final d:LJ/g0;

.field public final e:LJ/j0;

.field public final f:LJ/j0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lv/B;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/A;->a:Ljava/lang/Object;

    iput-object p2, p0, Lv/A;->b:Lv/B;

    const/4 p1, -0x1

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Lv/A;->c:LJ/g0;

    const/4 p1, 0x0

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Lv/A;->d:LJ/g0;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lv/A;->e:LJ/j0;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lv/A;->f:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a()Lv/A;
    .locals 3

    iget-object v0, p0, Lv/A;->d:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lv/A;->b:Lv/B;

    iget-object v1, v1, Lv/B;->d:LT/t;

    invoke-virtual {v1, p0}, LT/t;->add(Ljava/lang/Object;)Z

    iget-object v1, p0, Lv/A;->f:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv/A;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lv/A;->a()Lv/A;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lv/A;->e:LJ/j0;

    invoke-virtual {v2, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, LJ/g0;->i(I)V

    return-object p0
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, Lv/A;->d:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v1

    if-lez v1, :cond_2

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, LJ/g0;->i(I)V

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lv/A;->b:Lv/B;

    iget-object v0, v0, Lv/B;->d:LT/t;

    invoke-virtual {v0, p0}, LT/t;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lv/A;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv/A;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lv/A;->b()V

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Release should only be called once"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
