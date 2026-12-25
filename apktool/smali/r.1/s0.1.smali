.class public final Lr/s0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Lr/w0;

.field public e:LE2/v;

.field public f:J

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lr/w0;

.field public final synthetic j:LE2/v;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(Lr/w0;LE2/v;JLu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/s0;->i:Lr/w0;

    iput-object p2, p0, Lr/s0;->j:LE2/v;

    iput-wide p3, p0, Lr/s0;->k:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lr/s0;

    iget-object v2, p0, Lr/s0;->j:LE2/v;

    iget-wide v3, p0, Lr/s0;->k:J

    iget-object v1, p0, Lr/s0;->i:Lr/w0;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lr/s0;-><init>(Lr/w0;LE2/v;JLu2/d;)V

    iput-object p1, v6, Lr/s0;->h:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr/t0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/s0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/s0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/s0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/s0;->g:I

    sget-object v2, Lr/T;->e:Lr/T;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-wide v0, p0, Lr/s0;->f:J

    iget-object v4, p0, Lr/s0;->e:LE2/v;

    iget-object v5, p0, Lr/s0;->d:Lr/w0;

    iget-object v6, p0, Lr/s0;->h:Ljava/lang/Object;

    check-cast v6, Lr/w0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/s0;->h:Ljava/lang/Object;

    check-cast p1, Lr/t0;

    new-instance v1, Lr/r0;

    iget-object v5, p0, Lr/s0;->i:Lr/w0;

    invoke-direct {v1, v5, p1}, Lr/r0;-><init>(Lr/w0;Lr/t0;)V

    iget-object p1, v5, Lr/w0;->c:Lr/m;

    iget-object v4, p0, Lr/s0;->j:LE2/v;

    iget-wide v6, v4, LE2/v;->d:J

    iget-object v8, v5, Lr/w0;->d:Lr/T;

    iget-wide v9, p0, Lr/s0;->k:J

    if-ne v8, v2, :cond_2

    invoke-static {v9, v10}, LP0/o;->b(J)F

    move-result v8

    goto :goto_0

    :cond_2
    invoke-static {v9, v10}, LP0/o;->c(J)F

    move-result v8

    :goto_0
    invoke-virtual {v5, v8}, Lr/w0;->c(F)F

    move-result v8

    iput-object v5, p0, Lr/s0;->h:Ljava/lang/Object;

    iput-object v5, p0, Lr/s0;->d:Lr/w0;

    iput-object v4, p0, Lr/s0;->e:LE2/v;

    iput-wide v6, p0, Lr/s0;->f:J

    iput v3, p0, Lr/s0;->g:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, Lr/l;

    const/4 v10, 0x0

    invoke-direct {v9, v8, p1, v1, v10}, Lr/l;-><init>(FLr/m;Lr/r0;Lu2/d;)V

    iget-object p1, p1, Lr/m;->b:LV/r;

    invoke-static {p1, v9, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move-wide v0, v6

    move-object v6, v5

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-virtual {v6, p1}, Lr/w0;->c(F)F

    move-result p1

    iget-object v5, v5, Lr/w0;->d:Lr/T;

    const/4 v6, 0x0

    if-ne v5, v2, :cond_4

    const/4 v2, 0x2

    invoke-static {v0, v1, p1, v6, v2}, LP0/o;->a(JFFI)J

    move-result-wide v0

    goto :goto_2

    :cond_4
    invoke-static {v0, v1, v6, p1, v3}, LP0/o;->a(JFFI)J

    move-result-wide v0

    :goto_2
    iput-wide v0, v4, LE2/v;->d:J

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
