.class public final synthetic LV1/k3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LV1/S2;LJ/c0;LJ/c0;I)V
    .locals 0

    iput p4, p0, LV1/k3;->d:I

    iput-object p1, p0, LV1/k3;->e:LV1/S2;

    iput-object p2, p0, LV1/k3;->f:LJ/c0;

    iput-object p3, p0, LV1/k3;->g:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LV1/k3;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/k3;->f:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/k3;->e:LV1/S2;

    iget-object v2, v2, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v2, v1}, Lcom/ar/music/app/data/ProfileRepository;->discardStaged(Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-interface {v0, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, LV1/k3;->g:LJ/c0;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/k3;->f:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, LV1/k3;->e:LV1/S2;

    if-nez v0, :cond_0

    iget-object v0, p0, LV1/k3;->g:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v2, v1, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v2, v0}, Lcom/ar/music/app/data/ProfileRepository;->discardStaged(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v1}, LV1/S2;->n()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/k3;->f:LJ/c0;

    invoke-static {v0}, Lm0/d;->d(LJ/c0;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v2, 0x42f00000    # 120.0f

    cmpl-float v1, v1, v2

    iget-object v2, p0, LV1/k3;->e:LV1/S2;

    iget-object v3, p0, LV1/k3;->g:LJ/c0;

    if-lez v1, :cond_1

    invoke-static {v0}, Lm0/d;->d(LJ/c0;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v3}, Lm0/d;->c(LJ/c0;)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v1, v1, v4

    if-lez v1, :cond_1

    invoke-virtual {v2}, LV1/S2;->m()V

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lm0/d;->c(LJ/c0;)F

    move-result v1

    const/high16 v4, -0x3cfe0000    # -130.0f

    cmpg-float v1, v1, v4

    if-gez v1, :cond_2

    invoke-static {v3}, Lm0/d;->c(LJ/c0;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v0}, Lm0/d;->d(LJ/c0;)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v1, v1, v4

    if-lez v1, :cond_2

    invoke-virtual {v2}, LV1/S2;->x()V

    goto :goto_0

    :cond_2
    invoke-static {v3}, Lm0/d;->c(LJ/c0;)F

    move-result v1

    const/high16 v4, 0x43020000    # 130.0f

    cmpl-float v1, v1, v4

    if-lez v1, :cond_3

    invoke-static {v3}, Lm0/d;->c(LJ/c0;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v0}, Lm0/d;->d(LJ/c0;)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpl-float v0, v1, v0

    if-lez v0, :cond_3

    invoke-virtual {v2}, LV1/S2;->L()V

    :cond_3
    :goto_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
