.class public final LV1/D;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Landroid/app/Activity;

.field public final synthetic e:Z

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;ZZLu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/D;->d:Landroid/app/Activity;

    iput-boolean p2, p0, LV1/D;->e:Z

    iput-boolean p3, p0, LV1/D;->f:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/D;

    iget-boolean v0, p0, LV1/D;->e:Z

    iget-boolean v1, p0, LV1/D;->f:Z

    iget-object v2, p0, LV1/D;->d:Landroid/app/Activity;

    invoke-direct {p1, v2, v0, v1, p2}, LV1/D;-><init>(Landroid/app/Activity;ZZLu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/D;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/D;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object v0, p0, LV1/D;->d:Landroid/app/Activity;

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_1

    new-instance v2, Ld1/h;

    const/16 v4, 0x17

    invoke-direct {v2, v4, v0}, LA/G;-><init>(ILjava/lang/Object;)V

    iput-object v0, v2, Ld1/h;->f:Landroid/view/View;

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x23

    if-lt v0, v2, :cond_2

    new-instance v0, Ld1/Q;

    invoke-direct {v0, v1}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_0

    :cond_2
    if-lt v0, v3, :cond_3

    new-instance v0, Ld1/P;

    invoke-direct {v0, v1}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_0

    :cond_3
    new-instance v0, Ld1/O;

    invoke-direct {v0, v1}, Ld1/O;-><init>(Landroid/view/Window;)V

    :goto_0
    const/4 v1, 0x0

    iget-boolean v2, p0, LV1/D;->f:Z

    iget-boolean v3, p0, LV1/D;->e:Z

    if-eqz v3, :cond_4

    move v4, v2

    goto :goto_1

    :cond_4
    move v4, v1

    :goto_1
    xor-int/lit8 v4, v4, 0x1

    invoke-virtual {v0, v4}, Ld1/S;->r(Z)V

    if-eqz v3, :cond_5

    move v1, v2

    :cond_5
    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Ld1/S;->q(Z)V

    return-object p1
.end method
