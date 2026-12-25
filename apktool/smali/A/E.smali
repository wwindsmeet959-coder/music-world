.class public final synthetic LA/E;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final l:LA/E;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LA/E;

    const-string v4, "<init>(Landroid/view/View;)V"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, LA/A;

    const-string v3, "<init>"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, LA/E;->l:LA/E;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Landroid/view/View;

    new-instance v0, LA/A;

    invoke-direct {v0, p1}, LA/A;-><init>(Landroid/view/View;)V

    return-object v0
.end method
