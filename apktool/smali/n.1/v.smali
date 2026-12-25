.class public final Ln/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ln/v;


# instance fields
.field public final a:Ln/E;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Ln/v;

    new-instance v8, Ln/E;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v7, 0x3f

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {v0, v8}, Ln/v;-><init>(Ln/E;)V

    sput-object v0, Ln/v;->b:Ln/v;

    return-void
.end method

.method public constructor <init>(Ln/E;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln/v;->a:Ln/E;

    return-void
.end method


# virtual methods
.method public final a(Ln/v;)Ln/v;
    .locals 9

    const/4 v3, 0x0

    new-instance v7, Ln/v;

    new-instance v8, Ln/E;

    iget-object p1, p1, Ln/v;->a:Ln/E;

    iget-object v0, p0, Ln/v;->a:Ln/E;

    iget-object v1, p1, Ln/E;->a:Ln/x;

    if-nez v1, :cond_0

    iget-object v1, v0, Ln/E;->a:Ln/x;

    :cond_0
    iget-object v2, p1, Ln/E;->b:Ln/C;

    if-nez v2, :cond_1

    iget-object v2, v0, Ln/E;->b:Ln/C;

    :cond_1
    const-string v4, "<this>"

    iget-object v0, v0, Ln/E;->d:Ljava/util/Map;

    invoke-static {v4, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "map"

    iget-object p1, p1, Ln/E;->d:Ljava/util/Map;

    invoke-static {v4, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5, v0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v5, p1}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    const/16 v6, 0x10

    const/4 v4, 0x0

    move-object v0, v8

    invoke-direct/range {v0 .. v6}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {v7, v8}, Ln/v;-><init>(Ln/E;)V

    return-object v7
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Ln/v;

    if-eqz v0, :cond_0

    check-cast p1, Ln/v;

    iget-object p1, p1, Ln/v;->a:Ln/E;

    iget-object v0, p0, Ln/v;->a:Ln/E;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Ln/v;->a:Ln/E;

    invoke-virtual {v0}, Ln/E;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    sget-object v0, Ln/v;->b:Ln/v;

    invoke-virtual {p0, v0}, Ln/v;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "EnterTransition.None"

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "EnterTransition: \nFade - "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ln/v;->a:Ln/E;

    iget-object v2, v1, Ln/E;->a:Ln/x;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ln/x;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ",\nSlide - "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Ln/E;->b:Ln/C;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ln/C;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_2
    move-object v1, v3

    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\nShrink - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\nScale - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_2
    return-object v0
.end method
