.class public final LC/I;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lo/d;

.field public final synthetic f:J


# direct methods
.method public constructor <init>(Lo/d;JLu2/d;)V
    .locals 0

    iput-object p1, p0, LC/I;->e:Lo/d;

    iput-wide p2, p0, LC/I;->f:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LC/I;

    iget-object v0, p0, LC/I;->e:Lo/d;

    iget-wide v1, p0, LC/I;->f:J

    invoke-direct {p1, v0, v1, v2, p2}, LC/I;-><init>(Lo/d;JLu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LC/I;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LC/I;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LC/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LC/I;->d:I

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

    new-instance p1, Lb0/c;

    iget-wide v3, p0, LC/I;->f:J

    invoke-direct {p1, v3, v4}, Lb0/c;-><init>(J)V

    sget-object v3, LC/L;->d:Lo/S;

    iput v2, p0, LC/I;->d:I

    const/4 v4, 0x0

    const/16 v6, 0xc

    iget-object v1, p0, LC/I;->e:Lo/d;

    move-object v2, p1

    move-object v5, p0

    invoke-static/range {v1 .. v6}, Lo/d;->c(Lo/d;Ljava/lang/Object;Lo/l;LD2/c;Lu2/d;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
