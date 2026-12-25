.class public final LN1/f;
.super Ll/p;
.source "SourceFile"


# instance fields
.field public final synthetic g:LA/A;


# direct methods
.method public constructor <init>(ILA/A;)V
    .locals 0

    iput-object p2, p0, LN1/f;->g:LA/A;

    invoke-direct {p0, p1}, Ll/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    check-cast p1, LN1/b;

    check-cast p2, LN1/e;

    check-cast p3, LN1/e;

    iget-object p3, p0, LN1/f;->g:LA/A;

    iget-object p3, p3, LA/A;->e:Ljava/lang/Object;

    check-cast p3, LN1/j;

    iget-object v0, p2, LN1/e;->a:Landroid/graphics/Bitmap;

    iget-object v1, p2, LN1/e;->b:Ljava/util/Map;

    iget p2, p2, LN1/e;->c:I

    invoke-interface {p3, p1, v0, v1, p2}, LN1/j;->d(LN1/b;Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    return-void
.end method

.method public final e(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, LN1/b;

    check-cast p2, LN1/e;

    iget p1, p2, LN1/e;->c:I

    return p1
.end method
