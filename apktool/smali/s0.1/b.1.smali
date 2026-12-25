.class public final synthetic Ls0/b;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final l:Ls0/b;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, Ls0/b;

    const-string v4, "max(II)I"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, LG2/a;

    const-string v3, "max"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, Ls0/b;->l:Ls0/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
