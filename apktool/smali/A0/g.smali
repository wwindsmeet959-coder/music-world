.class public final LA0/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Z

.field public e:I

.field public synthetic f:F

.field public final synthetic g:LA0/h;


# direct methods
.method public constructor <init>(LA0/h;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA0/g;->g:LA0/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LA0/g;

    iget-object v1, p0, LA0/g;->g:LA0/h;

    invoke-direct {v0, v1, p2}, LA0/g;-><init>(LA0/h;Lu2/d;)V

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, v0, LA0/g;->f:F

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    check-cast p2, Lu2/d;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LA0/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA0/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA0/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA0/g;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-boolean v0, p0, LA0/g;->d:Z

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget p1, p0, LA0/g;->f:F

    iget-object v1, p0, LA0/g;->g:LA0/h;

    iget-object v3, v1, LA0/h;->a:LB0/n;

    iget-object v3, v3, LB0/n;->d:LB0/i;

    sget-object v4, LB0/h;->e:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_2

    move-object v3, v4

    :cond_2
    check-cast v3, LD2/e;

    if-eqz v3, :cond_6

    iget-object v1, v1, LA0/h;->a:LB0/n;

    iget-object v1, v1, LB0/n;->d:LB0/i;

    sget-object v4, LB0/q;->p:LB0/t;

    invoke-virtual {v1, v4}, LB0/i;->a(LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB0/g;

    iget-boolean v1, v1, LB0/g;->c:Z

    if-eqz v1, :cond_3

    neg-float p1, p1

    :cond_3
    const/4 v4, 0x0

    invoke-static {v4, p1}, La/a;->P(FF)J

    move-result-wide v4

    new-instance p1, Lb0/c;

    invoke-direct {p1, v4, v5}, Lb0/c;-><init>(J)V

    iput-boolean v1, p0, LA0/g;->d:Z

    iput v2, p0, LA0/g;->e:I

    invoke-interface {v3, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    move v0, v1

    :goto_0
    check-cast p1, Lb0/c;

    iget-wide v1, p1, Lb0/c;->a:J

    invoke-static {v1, v2}, Lb0/c;->e(J)F

    move-result p1

    if-eqz v0, :cond_5

    neg-float p1, p1

    :cond_5
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    return-object v0

    :cond_6
    const-string p1, "Required value was null."

    invoke-static {p1}, Ld1/r;->s(Ljava/lang/String;)V

    throw v4
.end method
