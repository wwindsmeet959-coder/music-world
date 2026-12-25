.class public final LV1/S3;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LJ/c0;


# direct methods
.method public constructor <init>(Ljava/lang/String;LV1/S2;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/S3;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/S3;->f:LV1/S2;

    iput-object p3, p0, LV1/S3;->g:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/S3;

    iget-object v0, p0, LV1/S3;->f:LV1/S2;

    iget-object v1, p0, LV1/S3;->g:LJ/c0;

    iget-object v2, p0, LV1/S3;->e:Ljava/lang/String;

    invoke-direct {p1, v2, v0, v1, p2}, LV1/S3;-><init>(Ljava/lang/String;LV1/S2;LJ/c0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/S3;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/S3;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/S3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/S3;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/S3;->e:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v1, 0x2

    if-ge p1, v1, :cond_2

    return-object v2

    :cond_2
    iput v3, p0, LV1/S3;->d:I

    const-wide/16 v3, 0x17c

    invoke-static {v3, v4, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    iget-object p1, p0, LV1/S3;->f:LV1/S2;

    iget-object v0, p1, LV1/S2;->n:LT2/A;

    iget-object v0, v0, LT2/A;->d:LT2/y;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->S:LV1/W3;

    iget-object v0, v0, LV1/W3;->a:Ljava/lang/String;

    sget-object v1, LV1/V3;->a:Ljava/util/List;

    iget-object v1, p0, LV1/S3;->g:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, LV1/S2;->R(Ljava/lang/String;)V

    :cond_4
    return-object v2
.end method
