.class public final LI0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LI0/x;

.field public final b:LI0/y;

.field public final c:I

.field public d:Z

.field public e:Landroid/graphics/Typeface;

.field public final f:Landroid/content/res/AssetManager;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/lang/String;LI0/y;ILI0/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, LI0/a;->a:LI0/x;

    iput-object p3, p0, LI0/a;->b:LI0/y;

    iput p4, p0, LI0/a;->c:I

    iput-object p1, p0, LI0/a;->f:Landroid/content/res/AssetManager;

    iput-object p2, p0, LI0/a;->g:Ljava/lang/String;

    sget-object p3, LI0/G;->a:LI0/G;

    const/4 p4, 0x0

    invoke-virtual {p3, p1, p2, p4, p5}, LI0/G;->a(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;LI0/x;)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, p0, LI0/a;->e:Landroid/graphics/Typeface;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LI0/a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LI0/a;

    iget-object v1, p1, LI0/a;->g:Ljava/lang/String;

    iget-object v3, p0, LI0/a;->g:Ljava/lang/String;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object p1, p1, LI0/a;->a:LI0/x;

    iget-object v1, p0, LI0/a;->a:LI0/x;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LI0/a;->g:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LI0/a;->a:LI0/x;

    iget-object v1, v1, LI0/x;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Font(assetManager, path="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LI0/a;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", weight="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LI0/a;->b:LI0/y;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", style="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LI0/a;->c:I

    invoke-static {v1}, LI0/s;->b(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
