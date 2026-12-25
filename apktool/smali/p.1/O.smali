.class public final Lp/O;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p0;
.implements Lu0/p;


# static fields
.field public static final s:Lp/n0;


# instance fields
.field public q:Z

.field public r:Lu0/Z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp/n0;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lp/n0;-><init>(I)V

    sput-object v0, Lp/O;->s:Lp/n0;

    return-void
.end method


# virtual methods
.method public final I0()Lp/P;
    .locals 3

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v0, Lp/P;->r:Lp/n0;

    invoke-static {p0, v0}, Lu0/f;->j(Lu0/m;Ljava/lang/Object;)Lu0/p0;

    move-result-object v0

    instance-of v2, v0, Lp/P;

    if-eqz v2, :cond_0

    move-object v1, v0

    check-cast v1, Lp/P;

    :cond_0
    return-object v1
.end method

.method public final h(Lu0/Z;)V
    .locals 1

    iput-object p1, p0, Lp/O;->r:Lu0/Z;

    iget-boolean v0, p0, Lp/O;->q:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object p1

    iget-boolean p1, p1, LV/p;->p:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lp/O;->r:Lu0/Z;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object p1

    iget-boolean p1, p1, LV/p;->p:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lp/O;->I0()Lp/P;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v0, p0, Lp/O;->r:Lu0/Z;

    invoke-virtual {p1, v0}, Lp/P;->I0(Ls0/r;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lp/O;->I0()Lp/P;

    move-result-object p1

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lp/P;->I0(Ls0/r;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lp/O;->s:Lp/n0;

    return-object v0
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
