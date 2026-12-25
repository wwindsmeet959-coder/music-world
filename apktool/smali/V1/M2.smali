.class public final LV1/M2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV1/S2;


# direct methods
.method public constructor <init>(LV1/S2;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/M2;->f:LV1/S2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LV1/M2;

    iget-object v1, p0, LV1/M2;->f:LV1/S2;

    invoke-direct {v0, v1, p2}, LV1/M2;-><init>(LV1/S2;Lu2/d;)V

    iput-object p1, v0, LV1/M2;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/M2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/M2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/M2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/M2;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LV1/M2;->e:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/M2;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-static {v1}, LQ2/y;->n(LQ2/w;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, LV1/M2;->f:LV1/S2;

    invoke-static {p1}, LV1/S2;->h(LV1/S2;)V

    iget-object p1, p1, LV1/S2;->m:LT2/Q;

    invoke-virtual {p1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/j4;

    iget-boolean p1, p1, LV1/j4;->F:Z

    if-eqz p1, :cond_3

    const-wide/16 v3, 0xfa

    goto :goto_1

    :cond_3
    const-wide/16 v3, 0x3e8

    :goto_1
    iput-object v1, p0, LV1/M2;->e:Ljava/lang/Object;

    iput v2, p0, LV1/M2;->d:I

    invoke-static {v3, v4, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
