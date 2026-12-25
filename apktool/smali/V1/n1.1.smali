.class public final LV1/n1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:J

.field public e:I

.field public f:I

.field public final synthetic g:LJ/f0;

.field public final synthetic h:[Z

.field public final synthetic i:Z

.field public final synthetic j:F

.field public final synthetic k:Z

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:LD2/a;


# direct methods
.method public constructor <init>(LJ/f0;[ZZFZLandroid/content/Context;LD2/a;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/n1;->g:LJ/f0;

    iput-object p2, p0, LV1/n1;->h:[Z

    iput-boolean p3, p0, LV1/n1;->i:Z

    iput p4, p0, LV1/n1;->j:F

    iput-boolean p5, p0, LV1/n1;->k:Z

    iput-object p6, p0, LV1/n1;->l:Landroid/content/Context;

    iput-object p7, p0, LV1/n1;->m:LD2/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 9

    new-instance p1, LV1/n1;

    iget v4, p0, LV1/n1;->j:F

    iget-boolean v5, p0, LV1/n1;->k:Z

    iget-object v1, p0, LV1/n1;->g:LJ/f0;

    iget-object v2, p0, LV1/n1;->h:[Z

    iget-boolean v3, p0, LV1/n1;->i:Z

    iget-object v6, p0, LV1/n1;->l:Landroid/content/Context;

    iget-object v7, p0, LV1/n1;->m:LD2/a;

    move-object v0, p1

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LV1/n1;-><init>(LJ/f0;[ZZFZLandroid/content/Context;LD2/a;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/n1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/n1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/n1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/n1;->f:I

    iget-object v2, p0, LV1/n1;->h:[Z

    const/4 v3, 0x2

    const/4 v4, 0x0

    iget-object v5, p0, LV1/n1;->g:LJ/f0;

    const/4 v6, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v3, :cond_0

    iget v1, p0, LV1/n1;->e:I

    iget-wide v7, p0, LV1/n1;->d:J

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-virtual {v5, p1}, LJ/f0;->i(F)V

    new-instance p1, LG1/c;

    const/4 v1, 0x7

    invoke-direct {p1, v1}, LG1/c;-><init>(I)V

    iput v6, p0, LV1/n1;->f:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v1

    invoke-interface {v1, p1, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    move v1, v4

    :cond_4
    aget-boolean p1, v2, v4

    if-nez p1, :cond_9

    new-instance p1, LG1/c;

    const/4 v9, 0x7

    invoke-direct {p1, v9}, LG1/c;-><init>(I)V

    iput-wide v7, p0, LV1/n1;->d:J

    iput v1, p0, LV1/n1;->e:I

    iput v3, p0, LV1/n1;->f:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v9

    invoke-static {v9}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v9

    invoke-interface {v9, p1, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v9

    sub-long/2addr v9, v7

    long-to-float p1, v9

    const v9, 0x4e6e6b28    # 1.0E9f

    div-float/2addr p1, v9

    iget-boolean v9, p0, LV1/n1;->i:Z

    if-eqz v9, :cond_6

    invoke-virtual {v5, p1}, LJ/f0;->i(F)V

    const v9, 0x3f0ccccd    # 0.55f

    cmpl-float p1, p1, v9

    if-ltz p1, :cond_4

    goto :goto_2

    :cond_6
    iget v9, p0, LV1/n1;->j:F

    mul-float/2addr p1, v9

    invoke-virtual {v5, p1}, LJ/f0;->i(F)V

    if-nez v1, :cond_8

    const v9, 0x409ccccd    # 4.9f

    cmpl-float v9, p1, v9

    if-ltz v9, :cond_8

    iget-boolean v1, p0, LV1/n1;->k:Z

    if-eqz v1, :cond_7

    sget-object v1, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    iget-object v9, p0, LV1/n1;->l:Landroid/content/Context;

    invoke-virtual {v1, v9}, Lcom/ar/music/app/playback/LaunchSound;->play(Landroid/content/Context;)V

    :cond_7
    move v1, v6

    :cond_8
    const v9, 0x40d33333    # 6.6f

    cmpl-float p1, p1, v9

    if-ltz p1, :cond_4

    :cond_9
    :goto_2
    aget-boolean p1, v2, v4

    if-nez p1, :cond_a

    iget-object p1, p0, LV1/n1;->m:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_a
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
