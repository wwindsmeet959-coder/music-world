.class public final LY1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LY1/c;

.field public final b:LA/G;

.field public final c:I


# direct methods
.method public constructor <init>(LA/G;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY1/i;->b:LA/G;

    sget-object p1, LY1/c;->d:LY1/c;

    iput-object p1, p0, LY1/i;->a:LY1/c;

    const p1, 0x7fffffff

    iput p1, p0, LY1/i;->c:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/CharSequence;)Ljava/util/List;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LY1/i;->b:LA/G;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LY1/h;

    invoke-direct {v1, v0, p0, p1}, LY1/h;-><init>(LA/G;LY1/i;Ljava/lang/CharSequence;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    invoke-virtual {v1}, LY1/h;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LY1/h;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
