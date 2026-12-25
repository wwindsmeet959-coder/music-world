.class public final Lr/m0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:J

.field public final synthetic f:Lr/n0;


# direct methods
.method public constructor <init>(Lr/n0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/m0;->f:Lr/n0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lr/m0;

    iget-object v1, p0, Lr/m0;->f:Lr/n0;

    invoke-direct {v0, v1, p2}, Lr/m0;-><init>(Lr/n0;Lu2/d;)V

    check-cast p1, Lb0/c;

    iget-wide p1, p1, Lb0/c;->a:J

    iput-wide p1, v0, Lr/m0;->e:J

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    check-cast p2, Lu2/d;

    new-instance p1, Lr/m0;

    iget-object v2, p0, Lr/m0;->f:Lr/n0;

    invoke-direct {p1, v2, p2}, Lr/m0;-><init>(Lr/n0;Lu2/d;)V

    iput-wide v0, p1, Lr/m0;->e:J

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/m0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/m0;->d:I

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

    iget-wide v3, p0, Lr/m0;->e:J

    iget-object p1, p0, Lr/m0;->f:Lr/n0;

    iget-object p1, p1, Lr/n0;->F:Lr/w0;

    iput v2, p0, Lr/m0;->d:I

    invoke-static {p1, v3, v4, p0}, Landroidx/compose/foundation/gestures/a;->a(Lr/w0;JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
