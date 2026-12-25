.class public final Lcom/ar/music/app/data/MoodDef;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final blurb:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final label:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "id"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "label"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "blurb"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/MoodDef;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/MoodDef;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/MoodDef;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/MoodDef;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/MoodDef;
    .locals 1

    const-string v0, "id"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "label"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "blurb"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/MoodDef;

    invoke-direct {v0, p1, p2, p3}, Lcom/ar/music/app/data/MoodDef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/MoodDef;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/MoodDef;

    iget-object v1, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getBlurb()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    return-object v0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ar/music/app/data/MoodDef;->id:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/MoodDef;->label:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/MoodDef;->blurb:Ljava/lang/String;

    const-string v3, "MoodDef(id="

    const-string v4, ", label="

    const-string v5, ", blurb="

    invoke-static {v3, v0, v4, v1, v5}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-static {v0, v2, v1}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
