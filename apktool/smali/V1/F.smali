.class public final LV1/F;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LJ/c0;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:Ld/i;


# direct methods
.method public constructor <init>(LJ/c0;LJ/c0;Ld/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/F;->e:LJ/c0;

    iput-object p2, p0, LV1/F;->f:LJ/c0;

    iput-object p3, p0, LV1/F;->g:Ld/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LV1/F;

    iget-object v1, p0, LV1/F;->e:LJ/c0;

    iget-object v2, p0, LV1/F;->f:LJ/c0;

    iget-object v3, p0, LV1/F;->g:Ld/i;

    invoke-direct {v0, v1, v2, v3, p2}, LV1/F;-><init>(LJ/c0;LJ/c0;Ld/i;Lu2/d;)V

    iput-object p1, v0, LV1/F;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/F;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/F;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/F;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/F;->e:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->c:Z

    sget-object v1, Lq2/y;->a:Lq2/y;

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/j4;

    iget-boolean p1, p1, LV1/j4;->U:Z

    if-nez p1, :cond_1

    iget-object p1, p0, LV1/F;->f:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/F;->g:Ld/i;

    :try_start_0
    const-string v0, "android.permission.RECORD_AUDIO"

    invoke-virtual {p1, v0}, Ld/i;->o(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_0
    return-object v1
.end method
