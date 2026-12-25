.class public final Lp/N;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements Lu0/b0;


# instance fields
.field public q:Lv/A;

.field public r:Z


# virtual methods
.method public final C0()V
    .locals 1

    iget-object v0, p0, Lp/N;->q:Lv/A;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lv/A;->b()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lp/N;->q:Lv/A;

    return-void
.end method

.method public final M()V
    .locals 3

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LC/c0;

    const/4 v2, 0x6

    invoke-direct {v1, v0, p0, v2}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p0, v1}, Lu0/f;->s(LV/p;LD2/a;)V

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Lv/A;

    iget-boolean v1, p0, Lp/N;->r:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, Lp/N;->q:Lv/A;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lv/A;->b()V

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lv/A;->a()Lv/A;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lp/N;->q:Lv/A;

    :cond_2
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
