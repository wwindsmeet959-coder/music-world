.class public final Lcom/ar/music/app/data/Palette;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final accent:Ljava/lang/String;

.field private final base:Ljava/lang/String;

.field private final deep:Ljava/lang/String;

.field private final glow:Ljava/lang/String;

.field private final ink:Ljava/lang/String;

.field private final key:Ljava/lang/String;

.field private final paper:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "ink"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "base"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "deep"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "accent"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "glow"

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paper"

    invoke-static {v0, p7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    iput-object p4, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    iput-object p5, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    iput-object p6, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    iput-object p7, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/Palette;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/Palette;
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    :cond_1
    move-object p9, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    :cond_3
    move-object v1, p4

    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    iget-object p5, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    :cond_4
    move-object v2, p5

    and-int/lit8 p2, p8, 0x20

    if-eqz p2, :cond_5

    iget-object p6, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    :cond_5
    move-object v3, p6

    and-int/lit8 p2, p8, 0x40

    if-eqz p2, :cond_6

    iget-object p7, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    :cond_6
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move-object p4, p9

    move-object p5, v0

    move-object p6, v1

    move-object p7, v2

    move-object p8, v3

    move-object p9, v4

    invoke-virtual/range {p2 .. p9}, Lcom/ar/music/app/data/Palette;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/Palette;
    .locals 9

    const-string v0, "key"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "ink"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "base"

    move-object v4, p3

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "deep"

    move-object v5, p4

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "accent"

    move-object v6, p5

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "glow"

    move-object v7, p6

    invoke-static {v0, p6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paper"

    move-object/from16 v8, p7

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/Palette;

    move-object v1, v0

    invoke-direct/range {v1 .. v8}, Lcom/ar/music/app/data/Palette;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/Palette;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/Palette;

    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final getAccent()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    return-object v0
.end method

.method public final getBase()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    return-object v0
.end method

.method public final getDeep()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    return-object v0
.end method

.method public final getGlow()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    return-object v0
.end method

.method public final getInk()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    return-object v0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    return-object v0
.end method

.method public final getPaper()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 10

    iget-object v0, p0, Lcom/ar/music/app/data/Palette;->key:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/Palette;->ink:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/Palette;->base:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/Palette;->deep:Ljava/lang/String;

    iget-object v4, p0, Lcom/ar/music/app/data/Palette;->accent:Ljava/lang/String;

    iget-object v5, p0, Lcom/ar/music/app/data/Palette;->glow:Ljava/lang/String;

    iget-object v6, p0, Lcom/ar/music/app/data/Palette;->paper:Ljava/lang/String;

    const-string v7, "Palette(key="

    const-string v8, ", ink="

    const-string v9, ", base="

    invoke-static {v7, v0, v8, v1, v9}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", deep="

    const-string v7, ", accent="

    invoke-static {v0, v2, v1, v3, v7}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", glow="

    const-string v2, ", paper="

    invoke-static {v0, v4, v1, v5, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ")"

    invoke-static {v0, v6, v1}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
