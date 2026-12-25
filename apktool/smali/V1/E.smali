.class public final LV1/E;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LJ/c0;

.field public final synthetic i:Ld/i;


# direct methods
.method public constructor <init>(Landroid/content/Context;LV1/S2;LJ/c0;LJ/c0;Ld/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/E;->e:Landroid/content/Context;

    iput-object p2, p0, LV1/E;->f:LV1/S2;

    iput-object p3, p0, LV1/E;->g:LJ/c0;

    iput-object p4, p0, LV1/E;->h:LJ/c0;

    iput-object p5, p0, LV1/E;->i:Ld/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, LV1/E;

    iget-object v1, p0, LV1/E;->e:Landroid/content/Context;

    iget-object v3, p0, LV1/E;->g:LJ/c0;

    iget-object v2, p0, LV1/E;->f:LV1/S2;

    iget-object v4, p0, LV1/E;->h:LJ/c0;

    iget-object v5, p0, LV1/E;->i:Ld/i;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LV1/E;-><init>(Landroid/content/Context;LV1/S2;LJ/c0;LJ/c0;Ld/i;Lu2/d;)V

    iput-object p1, v7, LV1/E;->d:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/E;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/E;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/E;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/E;->g:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/j4;

    iget-boolean p1, p1, LV1/j4;->c:Z

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    iget-object p1, p0, LV1/E;->e:Landroid/content/Context;

    const-string v1, "android.permission.RECORD_AUDIO"

    invoke-static {p1, v1}, La/a;->a0(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, LV1/E;->f:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->y(Z)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v1, v2, :cond_2

    iget-object v1, p0, LV1/E;->h:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    const-string v1, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p1, v1}, La/a;->a0(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LV1/E;->i:Ld/i;

    :try_start_0
    invoke-virtual {p1, v1}, Ld/i;->o(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_2
    :goto_1
    return-object v0
.end method
