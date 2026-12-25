.class public final synthetic LV1/C3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, LV1/C3;->d:I

    iput-object p1, p0, LV1/C3;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/C3;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/C3;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/C3;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LV1/C3;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Le0/d;

    const-string v0, "$this$onDrawBehind"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/C3;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc0/C;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/16 v9, 0x7e

    move-object v1, p1

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v5

    iget-object v0, p0, LV1/C3;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc0/J;

    const/16 v9, 0x7a

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v5

    iget-object v0, p0, LV1/C3;->g:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc0/J;

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v5

    iget-object v0, p0, LV1/C3;->h:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc0/J;

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lcom/ar/music/app/data/ProfileSaveResult;

    const-string v0, "result"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v1, p0, LV1/C3;->f:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    invoke-interface {v1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/ProfileSaveResult;->getOk()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v0, p0, LV1/C3;->g:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/C3;->e:Ljava/lang/Object;

    check-cast p1, LV1/S2;

    invoke-virtual {p1}, LV1/S2;->n()V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/ProfileSaveResult;->getError()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    const-string p1, "Could not save this profile. Try again."

    :cond_1
    iget-object v0, p0, LV1/C3;->h:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_3

    iget-object v0, p0, LV1/C3;->f:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_2

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/C3;->e:Ljava/lang/Object;

    check-cast v2, LV1/S2;

    iget-object v2, v2, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v2, v1}, Lcom/ar/music/app/data/ProfileRepository;->discardStaged(Ljava/lang/String;)V

    :cond_2
    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v0, p0, LV1/C3;->g:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    const/4 p1, 0x0

    iget-object v0, p0, LV1/C3;->h:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Landroid/net/Uri;

    if-eqz p1, :cond_4

    new-instance v6, LV1/C3;

    iget-object v0, p0, LV1/C3;->g:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LJ/c0;

    iget-object v0, p0, LV1/C3;->h:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LJ/c0;

    iget-object v0, p0, LV1/C3;->e:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, LV1/S2;

    iget-object v0, p0, LV1/C3;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LJ/c0;

    const/4 v5, 0x1

    move-object v0, v6

    move-object v1, v7

    invoke-direct/range {v0 .. v5}, LV1/C3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v0

    new-instance v1, LV1/L2;

    const/4 v2, 0x0

    invoke-direct {v1, v7, p1, v6, v2}, LV1/L2;-><init>(LV1/S2;Landroid/net/Uri;LV1/C3;Lu2/d;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
