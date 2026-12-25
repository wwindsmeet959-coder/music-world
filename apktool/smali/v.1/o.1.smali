.class public final Lv/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/d;


# instance fields
.field public final synthetic a:Lv/p;

.field public final synthetic b:LE2/w;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lv/p;LE2/w;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/o;->a:Lv/p;

    iput-object p2, p0, Lv/o;->b:LE2/w;

    iput p3, p0, Lv/o;->c:I

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 3

    iget-object v0, p0, Lv/o;->b:LE2/w;

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Lv/m;

    iget-object v1, p0, Lv/o;->a:Lv/p;

    iget v2, p0, Lv/o;->c:I

    invoke-virtual {v1, v0, v2}, Lv/p;->f(Lv/m;I)Z

    move-result v0

    return v0
.end method
