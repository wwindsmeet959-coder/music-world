.class public final Lr1/d;
.super Lr1/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lr1/c;)V
    .locals 1

    const-string v0, "initialExtras"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Lr1/c;-><init>()V

    iget-object v0, p0, Lr1/c;->a:Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lr1/c;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public final a(Lr1/b;)Ljava/lang/Object;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lr1/c;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
