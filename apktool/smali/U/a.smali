.class public final LU/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:LU/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LU/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LU/a;->e:LU/a;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
