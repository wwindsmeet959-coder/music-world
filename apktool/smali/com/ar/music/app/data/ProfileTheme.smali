.class public final Lcom/ar/music/app/data/ProfileTheme;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final c1:J

.field private final c2:J

.field private final c3:J

.field private final key:Ljava/lang/String;

.field private final label:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJJ)V
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "label"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    iput-wide p3, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    iput-wide p5, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    iput-wide p7, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/ProfileTheme;Ljava/lang/String;Ljava/lang/String;JJJILjava/lang/Object;)Lcom/ar/music/app/data/ProfileTheme;
    .locals 9

    move-object v0, p0

    and-int/lit8 v1, p9, 0x1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, p1

    :goto_0
    and-int/lit8 v2, p9, 0x2

    if-eqz v2, :cond_1

    iget-object v2, v0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v2, p2

    :goto_1
    and-int/lit8 v3, p9, 0x4

    if-eqz v3, :cond_2

    iget-wide v3, v0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    goto :goto_2

    :cond_2
    move-wide v3, p3

    :goto_2
    and-int/lit8 v5, p9, 0x8

    if-eqz v5, :cond_3

    iget-wide v5, v0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    goto :goto_3

    :cond_3
    move-wide v5, p5

    :goto_3
    and-int/lit8 v7, p9, 0x10

    if-eqz v7, :cond_4

    iget-wide v7, v0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    goto :goto_4

    :cond_4
    move-wide/from16 v7, p7

    :goto_4
    move-object p1, v1

    move-object p2, v2

    move-wide p3, v3

    move-wide p5, v5

    move-wide/from16 p7, v7

    invoke-virtual/range {p0 .. p8}, Lcom/ar/music/app/data/ProfileTheme;->copy(Ljava/lang/String;Ljava/lang/String;JJJ)Lcom/ar/music/app/data/ProfileTheme;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    return-wide v0
.end method

.method public final component4()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    return-wide v0
.end method

.method public final component5()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;JJJ)Lcom/ar/music/app/data/ProfileTheme;
    .locals 10

    const-string v0, "key"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "label"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/ProfileTheme;

    move-object v1, v0

    move-wide v4, p3

    move-wide v6, p5

    move-wide/from16 v8, p7

    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/ProfileTheme;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/ProfileTheme;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/ProfileTheme;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    iget-wide v5, p1, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    iget-wide v5, p1, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget-wide v3, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    iget-wide v5, p1, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getC1()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    return-wide v0
.end method

.method public final getC2()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    return-wide v0
.end method

.method public final getC3()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    return-wide v0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    return-object v0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-wide v2, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v1, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    iget-object v0, p0, Lcom/ar/music/app/data/ProfileTheme;->key:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/ProfileTheme;->label:Ljava/lang/String;

    iget-wide v2, p0, Lcom/ar/music/app/data/ProfileTheme;->c1:J

    iget-wide v4, p0, Lcom/ar/music/app/data/ProfileTheme;->c2:J

    iget-wide v6, p0, Lcom/ar/music/app/data/ProfileTheme;->c3:J

    const-string v8, "ProfileTheme(key="

    const-string v9, ", label="

    const-string v10, ", c1="

    invoke-static {v8, v0, v9, v1, v10}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", c2="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", c3="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-static {v6, v7, v1, v0}, LB/j;->h(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
