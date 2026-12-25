.class public final Lr/l0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lr/n0;

.field public final synthetic f:F

.field public final synthetic g:F


# direct methods
.method public constructor <init>(Lr/n0;FFLu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/l0;->e:Lr/n0;

    iput p2, p0, Lr/l0;->f:F

    iput p3, p0, Lr/l0;->g:F

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lr/l0;

    iget v0, p0, Lr/l0;->f:F

    iget v1, p0, Lr/l0;->g:F

    iget-object v2, p0, Lr/l0;->e:Lr/n0;

    invoke-direct {p1, v2, v0, v1, p2}, Lr/l0;-><init>(Lr/n0;FFLu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/l0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/l0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/l0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/l0;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/l0;->e:Lr/n0;

    iget-object p1, p1, Lr/n0;->F:Lr/w0;

    iget v1, p0, Lr/l0;->f:F

    iget v3, p0, Lr/l0;->g:F

    invoke-static {v1, v3}, La/a;->P(FF)J

    move-result-wide v3

    iput v2, p0, Lr/l0;->d:I

    invoke-static {p1, v3, v4, p0}, Landroidx/compose/foundation/gestures/a;->a(Lr/w0;JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
