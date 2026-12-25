.class public final Lv/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LS/c;

.field public final b:LF/v;

.field public final c:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(LS/c;LF/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/v;->a:LS/c;

    iput-object p2, p0, Lv/v;->b:LF/v;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lv/v;->c:Ljava/util/LinkedHashMap;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;ILjava/lang/Object;)LD2/e;
    .locals 5

    iget-object v0, p0, Lv/v;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv/u;

    const/4 v2, 0x1

    const v3, 0x53af4291

    if-eqz v1, :cond_0

    iget v4, v1, Lv/u;->c:I

    if-ne v4, p2, :cond_0

    iget-object v4, v1, Lv/u;->b:Ljava/lang/Object;

    invoke-static {v4, p3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object p1, v1, Lv/u;->d:LR/a;

    if-nez p1, :cond_1

    new-instance p1, LG/o;

    iget-object p2, v1, Lv/u;->e:Lv/v;

    const/4 p3, 0x6

    invoke-direct {p1, p2, v1, p3}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p2, LR/a;

    invoke-direct {p2, v3, v2, p1}, LR/a;-><init>(IZLq2/e;)V

    iput-object p2, v1, Lv/u;->d:LR/a;

    :goto_0
    move-object p1, p2

    goto :goto_1

    :cond_0
    new-instance v1, Lv/u;

    invoke-direct {v1, p0, p2, p1, p3}, Lv/u;-><init>(Lv/v;ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v1, Lv/u;->d:LR/a;

    if-nez p1, :cond_1

    new-instance p1, LG/o;

    const/4 p2, 0x6

    invoke-direct {p1, p0, v1, p2}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p2, LR/a;

    invoke-direct {p2, v3, v2, p1}, LR/a;-><init>(IZLq2/e;)V

    iput-object p2, v1, Lv/u;->d:LR/a;

    goto :goto_0

    :cond_1
    :goto_1
    return-object p1
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, Lv/v;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv/u;

    if-eqz v1, :cond_1

    iget-object v0, v1, Lv/u;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lv/v;->b:LF/v;

    invoke-virtual {v1}, LF/v;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/i;

    iget-object v2, v1, Lu/i;->d:LC/l;

    invoke-virtual {v2, p1}, LC/l;->b(Ljava/lang/Object;)I

    move-result p1

    const/4 v2, -0x1

    if-eq p1, v2, :cond_2

    invoke-virtual {v1, p1}, Lu/i;->b(I)Ljava/lang/Object;

    move-result-object v0

    :cond_2
    :goto_0
    return-object v0
.end method
